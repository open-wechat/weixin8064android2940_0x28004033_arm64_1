package g24;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.story.ui.view.CommentAvatarImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public final class f0 extends c2 {

    /* renamed from: d */
    public final ArrayList f235256d;

    /* renamed from: e */
    public final String f235257e;

    /* renamed from: f */
    public final HashMap f235258f;

    public f0(ArrayList bubbleDatas) {
        kotlin.jvm.internal.o.g(bubbleDatas, "bubbleDatas");
        this.f235256d = bubbleDatas;
        this.f235257e = "MicroMsg.StoryVisitorListAdapter";
        this.f235258f = new HashMap();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235256d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c0 holder = (c0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f235256d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        x14.a aVar = (x14.a) obj;
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class));
        CommentAvatarImageView commentAvatarImageView = holder.f235242e;
        String userName = aVar.f419397a;
        wVar.ga(commentAvatarImageView, userName);
        boolean z16 = false;
        if (aVar.f419402f) {
            commentAvatarImageView.setBackground(commentAvatarImageView.getContext().getResources().getDrawable(R.drawable.b4e));
            int i17 = holder.f235241d;
            commentAvatarImageView.setPadding(i17, i17, i17, i17);
            commentAvatarImageView.setHintBg(commentAvatarImageView.getContext().getResources().getColor(R.color.a7f));
        } else {
            commentAvatarImageView.setBackground(null);
            commentAvatarImageView.setPadding(0, 0, 0, 0);
            commentAvatarImageView.setHintBg(0);
        }
        HashMap map = holder.f235244g.f235258f;
        v14.v vVar = v14.w.f377876t;
        if (!x8.D0(vVar.e(), userName) && vVar.g().d1(userName).y0()) {
            z16 = true;
        }
        map.put(userName, Boolean.valueOf(z16));
        commentAvatarImageView.getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        if (!TextUtils.equals(commentAvatarImageView.f161992d, userName)) {
            commentAvatarImageView.f161992d = userName;
        }
        commentAvatarImageView.setOnClickListener(new b0(aVar, holder));
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(aVar.f419397a, true);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        TextView textView = holder.f235243f;
        Context context = textView.getContext();
        String strL2 = d3VarN != null ? d3VarN.l2() : null;
        if (strL2 == null) {
            strL2 = "";
        }
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f235256d.clone();
        View viewInflate = View.inflate(parent.getContext(), R.layout.cww, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c0(this, viewInflate, 0, 2, null);
    }
}
