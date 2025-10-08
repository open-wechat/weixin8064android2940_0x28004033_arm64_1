package g24;

import android.content.Context;
import android.text.SpannableString;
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
public final class w extends c2 {

    /* renamed from: d */
    public final ArrayList f235291d;

    /* renamed from: e */
    public final String f235292e;

    /* renamed from: f */
    public final HashMap f235293f;

    /* renamed from: g */
    public e24.j f235294g;

    /* renamed from: h */
    public di5.l f235295h;

    public w(ArrayList commentDatas) {
        kotlin.jvm.internal.o.g(commentDatas, "commentDatas");
        this.f235291d = commentDatas;
        this.f235292e = "MicroMsg.StoryCommentListAdapter";
        this.f235293f = new HashMap();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235291d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        String strValueOf;
        s holder = (s) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f235291d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        x14.a aVar = (x14.a) obj;
        holder.itemView.setOnClickListener(new t(this, aVar));
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(aVar.f419397a, true);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        TextView textView = holder.f235282f;
        Context context = textView.getContext();
        String strL2 = d3VarN != null ? d3VarN.l2() : null;
        if (strL2 == null) {
            strL2 = "";
        }
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize);
        d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(aVar.f419406j, true);
        x90.x xVar2 = (x90.x) n0.c(x90.x.class);
        Context context2 = textView.getContext();
        String strL22 = d3VarN2 != null ? d3VarN2.l2() : null;
        String str = strL22 != null ? strL22 : "";
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize2);
        if (aVar.f419408l != 0) {
            strValueOf = ((Object) spannableStringJ) + ' ' + textView.getContext().getResources().getString(R.string.y0) + ' ' + ((Object) spannableStringJ2);
        } else {
            strValueOf = String.valueOf(spannableStringJ);
        }
        textView.setText(strValueOf);
        x90.x xVar3 = (x90.x) n0.c(x90.x.class);
        TextView textView2 = holder.f235283g;
        Context context3 = textView2.getContext();
        float textSize3 = textView2.getTextSize();
        ((w90.e) xVar3).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, aVar.f419398b, textSize3));
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class));
        CommentAvatarImageView commentAvatarImageView = holder.f235281e;
        String userName = aVar.f419397a;
        wVar.ga(commentAvatarImageView, userName);
        if (aVar.f419402f) {
            commentAvatarImageView.setBackground(commentAvatarImageView.getContext().getResources().getDrawable(R.drawable.b4e));
            int i17 = holder.f235280d;
            commentAvatarImageView.setPadding(i17, i17, i17, i17);
        } else {
            commentAvatarImageView.setBackground(null);
            commentAvatarImageView.setPadding(0, 0, 0, 0);
        }
        HashMap map = holder.f235284h.f235293f;
        v14.v vVar = v14.w.f377876t;
        map.put(userName, Boolean.valueOf(!x8.D0(vVar.e(), userName) && vVar.g().d1(userName).y0()));
        commentAvatarImageView.getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        if (!TextUtils.equals(commentAvatarImageView.f161992d, userName)) {
            commentAvatarImageView.f161992d = userName;
        }
        commentAvatarImageView.setOnClickListener(new r(aVar, holder));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.cwx, null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new s(this, viewInflate, 0, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(java.util.List r8) {
        /*
            r7 = this;
            java.lang.String r0 = "newComments"
            kotlin.jvm.internal.o.g(r8, r0)
            java.util.HashMap r0 = r7.f235293f
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L61
            java.lang.Object r1 = r0.next()
            java.lang.String r3 = "next(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            v14.v r3 = v14.w.f377876t
            java.lang.String r4 = r3.e()
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.D0(r4, r5)
            r5 = 1
            if (r4 != 0) goto L51
            e24.g r3 = r3.g()
            java.lang.Object r4 = r1.getKey()
            java.lang.String r6 = "<get-key>(...)"
            kotlin.jvm.internal.o.f(r4, r6)
            java.lang.String r4 = (java.lang.String) r4
            e24.f r3 = r3.d1(r4)
            boolean r3 = r3.y0()
            if (r3 == 0) goto L51
            r3 = r5
            goto L52
        L51:
            r3 = r2
        L52:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.o.b(r3, r1)
            if (r1 != 0) goto L10
            goto L62
        L61:
            r5 = r2
        L62:
            if (r5 == 0) goto L70
            java.util.ArrayList r0 = r7.f235291d
            r0.clear()
            r0.addAll(r8)
            r7.notifyDataSetChanged()
            goto L81
        L70:
            g24.v r0 = new g24.v
            r0.<init>(r7, r8)
            androidx.recyclerview.widget.c0 r0 = androidx.recyclerview.widget.h0.a(r0, r2)
            g24.u r1 = new g24.u
            r1.<init>(r7, r8)
            r0.a(r1)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g24.w.v(java.util.List):void");
    }
}
