package sb2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;
import org.json.JSONObject;
import pp2.qa;
import qb2.fd;
import qb2.q9;
import wq4.mf1;
import wq4.xa1;
import yc2.i4;
import yc2.u3;

/* loaded from: classes3.dex */
public class r1 extends r62.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    @Override // r62.h
    public di5.l b(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new q1(msg, this);
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        Object objB = msg.B();
        mf1 mf1Var = objB instanceof mf1 ? (mf1) objB : null;
        if (mf1Var != null) {
            String string = mf1Var.getString(2);
            if (string != null) {
                boolean z16 = mf1Var.getBoolean(3);
                j72.t tVar = j72.t.f278342a;
                holder.f318002e.b(z16 ? tVar.c(string) : TextUtils.concat(tVar.c(string), " ", context.getString(R.string.lkv)));
            }
            if (mf1Var.getBoolean(3)) {
                View view = holder.f318004g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemProduct", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemProduct", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = holder.f318004g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemProduct", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemProduct", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (k4.f304092a.A1()) {
                JSONObject jSONObject = new JSONObject();
                yc2.p2[] p2VarArr = yc2.p2.f434243d;
                jSONObject.put("type", 33);
                jSONObject.put("commentid", msg.e());
                String string2 = mf1Var.getString(0);
                jSONObject.put("productid", string2 != null ? string2 : "");
                jSONObject.put("comment_type", mf1Var.getInteger(5));
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
                return;
            }
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC2;
            u3 u3Var = u3.R;
            String string3 = mf1Var.getString(0);
            String str = string3 == null ? "" : string3;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("commentid", msg.e());
            jSONObject2.put("comment_type", mf1Var.getInteger(5));
            yc2.p0.Zb(p0Var, u3Var, null, str, null, null, null, 0, 0L, jSONObject2, null, null, null, false, null, 16120, null);
        }
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new q9(msg);
    }

    @Override // r62.h
    public int m() {
        return 20113;
    }
}
