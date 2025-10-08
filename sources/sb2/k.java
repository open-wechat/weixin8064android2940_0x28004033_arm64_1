package sb2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.fd;
import qb2.vc;
import wq4.ku1;
import yc2.q3;
import yc2.v3;
import yc2.w3;

/* loaded from: classes3.dex */
public class k extends r62.h {

    /* renamed from: i */
    public static final h f354506i = new h(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemAnnoucement", "onBindWelcomeMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemAnnoucement", "onBindWelcomeMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        MMNeat7extView mMNeat7extView = holder.f318002e;
        kotlin.jvm.internal.o.e(mMNeat7extView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView");
        FinderLiveFoldTextView finderLiveFoldTextView = (FinderLiveFoldTextView) mMNeat7extView;
        if (msg.v().length() > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(context.getString(R.string.d4h));
            sb6.append(' ');
            String strJ = msg.j();
            sb6.append(wk5.n0.q0(strJ != null ? strJ : "").toString());
            sb6.append('\n');
            sb6.append(wk5.n0.q0(msg.v()).toString());
            string = sb6.toString();
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(context.getString(R.string.d4h));
            sb7.append(' ');
            String strJ2 = msg.j();
            sb7.append(strJ2 != null ? strJ2 : "");
            string = sb7.toString();
        }
        String str = string;
        h hVar = f354506i;
        r62.a aVar = this.f342825a;
        hVar.a(str, finderLiveFoldTextView, aVar.g(), this.f342832h, aVar.h(i16), holder);
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.a1k));
        mMNeat7extView.setTag(R.id.e68, hVar.b());
        finderLiveFoldTextView.setUnFoldListener(new i(this, i16, str));
        finderLiveFoldTextView.setFoldListener(new j(this, i16));
        if (finderLiveFoldTextView.isFolding) {
            Set setL = aVar.l();
            if ((setL == null || setL.contains(Integer.valueOf(i16))) ? false : true) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                JSONObject jSONObject = new JSONObject();
                v3[] v3VarArr = v3.f434640d;
                w3[] w3VarArr = w3.f434667d;
                jSONObject.put("type", 2);
                boolean z16 = x8.f182599a;
                jSONObject.put("doc", eo.r0.b(str, ProtocolPackage.ServerEncoding));
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                p0Var.getClass();
                yc2.p0.Ma(p0Var, q3.R, string2, 0L, null, null, null, null, null, 252, null);
                Set setL2 = aVar.l();
                if (setL2 != null) {
                    setL2.add(Integer.valueOf(i16));
                }
            }
        }
    }

    @Override // r62.h
    public fd e(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new vc(msg);
    }

    @Override // r62.h
    public int m() {
        return 100000;
    }
}
