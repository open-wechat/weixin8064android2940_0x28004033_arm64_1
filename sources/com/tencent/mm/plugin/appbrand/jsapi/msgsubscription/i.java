package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.app.Application;
import android.content.Context;
import android.graphics.Paint;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.WordingInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Map;
import uw0.p1;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f77478d;

    /* renamed from: e */
    public final /* synthetic */ List f77479e;

    /* renamed from: f */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77480f;

    /* renamed from: g */
    public final /* synthetic */ boolean f77481g;

    /* renamed from: h */
    public final /* synthetic */ boolean f77482h;

    /* renamed from: i */
    public final /* synthetic */ SubscribeMsgRequestResult f77483i;

    /* renamed from: m */
    public final /* synthetic */ int f77484m;

    /* renamed from: n */
    public final /* synthetic */ Map f77485n;

    public i(Context context, List list, GetSubscribeMsgListExecutor getSubscribeMsgListExecutor, boolean z16, boolean z17, SubscribeMsgRequestResult subscribeMsgRequestResult, int i16, Map map) {
        this.f77478d = context;
        this.f77479e = list;
        this.f77480f = getSubscribeMsgListExecutor;
        this.f77481g = z16;
        this.f77482h = z17;
        this.f77483i = subscribeMsgRequestResult;
        this.f77484m = i16;
        this.f77485n = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77480f;
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f77483i;
        h hVar = new h(getSubscribeMsgListExecutor, subscribeMsgRequestResult);
        Context context = this.f77478d;
        if (context instanceof Application) {
            hVar.invoke(2, this.f77479e, Boolean.FALSE);
            m2.s("AppBrandSubscribeMsg.GetSubscribeMsgListExecutor", "a context which is Application to perform show dialog will case [UnsupportedOperationException] here", null);
            return;
        }
        List list = this.f77479e;
        boolean z16 = this.f77482h;
        f fVar = new f(z16, hVar, getSubscribeMsgListExecutor, this.f77485n, list, subscribeMsgRequestResult, context);
        boolean z17 = this.f77481g;
        getSubscribeMsgListExecutor.getClass();
        getSubscribeMsgListExecutor.f77443m = new p1(context, list, fVar, z17, z16, new j(getSubscribeMsgListExecutor));
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor2 = this.f77480f;
        p1 p1VarC = getSubscribeMsgListExecutor2.c();
        SubscribeMsgRequestResult subscribeMsgRequestResult2 = this.f77483i;
        String str2 = subscribeMsgRequestResult2.f67675u;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        p1VarC.T = str2;
        TextView textView = p1VarC.f376361p;
        textView.setText(str2);
        textView.setContentDescription(p1VarC.T);
        p1 p1VarC2 = getSubscribeMsgListExecutor2.c();
        String str4 = subscribeMsgRequestResult2.f67676v;
        if (str4 == null) {
            str4 = "";
        }
        p1VarC2.k(str4);
        p1 p1VarC3 = getSubscribeMsgListExecutor2.c();
        String value = subscribeMsgRequestResult2.f67663f;
        kotlin.jvm.internal.o.g(value, "value");
        TextView textView2 = p1VarC3.f376360o;
        textView2.setText(value);
        textView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView2.getPaint().setStrokeWidth(0.8f);
        p1 p1VarC4 = getSubscribeMsgListExecutor2.c();
        WordingInfo wordingInfo = subscribeMsgRequestResult2.f67668n;
        if (wordingInfo != null && (str = wordingInfo.f67705h) != null) {
            str3 = str;
        }
        p1VarC4.N = str3;
        p1 p1VarC5 = getSubscribeMsgListExecutor2.c();
        String value2 = subscribeMsgRequestResult2.f67662e;
        kotlin.jvm.internal.o.g(value2, "value");
        p1VarC5.M = value2;
        p1 p1VarC6 = getSubscribeMsgListExecutor2.c();
        kotlin.jvm.internal.o.d(wordingInfo);
        String value3 = wordingInfo.f67701d;
        kotlin.jvm.internal.o.g(value3, "value");
        TextView textView3 = p1VarC6.f376359n;
        textView3.setText(value3);
        textView3.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView3.getPaint().setStrokeWidth(0.8f);
        p1 p1VarC7 = getSubscribeMsgListExecutor2.c();
        kotlin.jvm.internal.o.d(wordingInfo);
        String value4 = wordingInfo.f67702e;
        kotlin.jvm.internal.o.g(value4, "value");
        p1VarC7.f376364s.setText(value4);
        p1 p1VarC8 = getSubscribeMsgListExecutor2.c();
        kotlin.jvm.internal.o.d(wordingInfo);
        String value5 = wordingInfo.f67703f;
        kotlin.jvm.internal.o.g(value5, "value");
        p1VarC8.f376363r.setText(value5);
        getSubscribeMsgListExecutor2.c().V = R.drawable.cbh;
        if (this.f77484m == 2) {
            p1 p1VarC9 = getSubscribeMsgListExecutor2.c();
            kotlin.jvm.internal.o.d(wordingInfo);
            p1VarC9.h(wordingInfo.f67704g);
            getSubscribeMsgListExecutor2.c().A.setChecked(subscribeMsgRequestResult2.f67661d);
        }
        p1 p1VarC10 = getSubscribeMsgListExecutor2.c();
        p1VarC10.S = false;
        p1VarC10.f376370y.setVisibility(8);
        getSubscribeMsgListExecutor2.c().L = new g(subscribeMsgRequestResult2, this.f77485n);
        e eVar = getSubscribeMsgListExecutor2.f77442i;
        if (eVar != null) {
            ((q) eVar).b(getSubscribeMsgListExecutor2.c());
        }
    }
}
