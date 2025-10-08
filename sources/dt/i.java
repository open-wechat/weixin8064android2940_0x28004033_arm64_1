package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAskShareMvvmView;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class i extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        xn4.c cVarK;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.d dVar = new ju0.d();
        xn4.x xVarG = item.f348870e.G();
        if (xVarG != null && (cVarK = xVarG.k()) != null) {
            String strK = cVarK.k();
            if (strK == null) {
                strK = "";
            }
            dVar.f284159e = strK;
            String strP = cVarK.p();
            if (strP == null) {
                strP = "";
            }
            dVar.f284164m = strP;
            String title = cVarK.getTitle();
            kotlin.jvm.internal.o.g(title, "<set-?>");
            dVar.f284161g = title;
            String thumbUrl = cVarK.getThumbUrl();
            dVar.f284160f = thumbUrl != null ? thumbUrl : "";
            String strO = cVarK.o();
            kotlin.jvm.internal.o.g(strO, "<set-?>");
            dVar.f284168q = strO;
            dVar.f284165n = cVarK.getCount();
            dVar.f284167p = dVar.c(cVarK.m());
            String str = dVar.f284159e;
            dVar.f284158d = kotlin.jvm.internal.o.b(str, "photo") ? ju0.c.f284154d : kotlin.jvm.internal.o.b(str, "video") ? ju0.c.f284155e : ju0.c.f284156f;
            dVar.a();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.f181960a.getString(R.string.o3o));
        if (dVar.f284164m.length() > 0) {
            sb6.append(" \u00b7 ");
            sb6.append(dVar.f284164m);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        dVar.f284163i = string;
        dVar.f284171t = new g(item, this);
        dVar.f284172u = h.f215866d;
        mvvmView.setOnClickListener(new f(this, mvvmView, item));
        mvvmView.setViewModel(dVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String appId;
        String path;
        String strM;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.x xVarG = item.f348870e.G();
        i40.d0 d0Var = new i40.d0();
        String str = "";
        if (xVarG == null || (appId = xVarG.getAppId()) == null) {
            appId = "";
        }
        d0Var.f266620a = appId;
        if (xVarG == null || (path = xVarG.getPath()) == null) {
            path = "";
        }
        d0Var.f266621b = path;
        if (xVarG != null && (strM = xVarG.m()) != null) {
            str = strM;
        }
        d0Var.f266622c = str;
        d0Var.f266623d = Boolean.valueOf(xVarG != null && xVarG.o() == 1);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        if ((xVarG != null ? xVarG.k() : null) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("shareImageCardFlag", 1);
            liteAppReferrerInfo.extraData = jSONObject;
            d0Var.f266644y = liteAppReferrerInfo;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new e(d0Var));
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingAskShareMvvmView chattingAskShareMvvmView = new ChattingAskShareMvvmView(context, null, 0, 6, null);
        chattingAskShareMvvmView.setId(R.id.tr_);
        containerView.addView(chattingAskShareMvvmView, -2, -2);
    }
}
