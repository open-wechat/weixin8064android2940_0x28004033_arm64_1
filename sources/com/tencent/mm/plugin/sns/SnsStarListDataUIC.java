package com.tencent.mm.plugin.sns;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;
import pq3.a4;
import pq3.d4;
import pq3.y3;
import pw3.k;
import rd5.t0;
import uh5.a;

/* loaded from: classes4.dex */
public final class SnsStarListDataUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public k f152775d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f152776e;

    /* renamed from: f, reason: collision with root package name */
    public int f152777f;

    /* renamed from: g, reason: collision with root package name */
    public int f152778g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f152779h;

    /* renamed from: i, reason: collision with root package name */
    public String f152780i;

    /* renamed from: m, reason: collision with root package name */
    public int f152781m;

    /* renamed from: n, reason: collision with root package name */
    public long f152782n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f152783o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f152784p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f152785q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f152786r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f152787s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsStarListDataUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f152776e = new ArrayList();
        this.f152780i = "";
        this.f152785q = true;
        final b0 b0Var = b0.f50648d;
        this.f152787s = new IListener<SnsStarFeedOperateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1
            {
                this.__eventId = 778735630;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1");
                SnsStarFeedOperateEvent event = (SnsStarFeedOperateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1");
                o.g(event, "event");
                ((t0) t0.f344539d).B(new d4(event, this.f152788d));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1");
                return false;
            }
        };
    }

    public static final int B3(SnsStarListDataUIC snsStarListDataUIC, String str) {
        SnsMethodCalculate.markStartTimeMs("access$findPosition", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        snsStarListDataUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("findPosition", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        Iterator it = snsStarListDataUIC.f152776e.iterator();
        int i16 = -1;
        int i17 = -1;
        while (true) {
            if (!it.hasNext()) {
                SnsMethodCalculate.markEndTimeMs("findPosition", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
                break;
            }
            i17++;
            if (((SnsInfo) it.next()).getSnsId().equals(str)) {
                SnsMethodCalculate.markEndTimeMs("findPosition", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
                i16 = i17;
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$findPosition", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        return i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01f1, code lost:
    
        if (r3.I3(r5) == r6) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(com.tencent.mm.plugin.sns.SnsStarListDataUIC r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.SnsStarListDataUIC.C3(com.tencent.mm.plugin.sns.SnsStarListDataUIC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ ArrayList D3(SnsStarListDataUIC snsStarListDataUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getList$p", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        ArrayList arrayList = snsStarListDataUIC.f152776e;
        SnsMethodCalculate.markEndTimeMs("access$getList$p", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        return arrayList;
    }

    public static final /* synthetic */ String E3(SnsStarListDataUIC snsStarListDataUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getUserName$p", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        String str = snsStarListDataUIC.f152780i;
        SnsMethodCalculate.markEndTimeMs("access$getUserName$p", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        return str;
    }

    public static final /* synthetic */ Object F3(SnsStarListDataUIC snsStarListDataUIC, List list, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("access$initFixData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        Object objG3 = snsStarListDataUIC.G3(list, continuation);
        SnsMethodCalculate.markEndTimeMs("access$initFixData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        return objG3;
    }

    public final Object G3(List list, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("initFixData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        o0 o0Var = p1.f293214a;
        Object objG = l.g(kotlinx.coroutines.internal.b0.f293133a, new y3(list, this, null), continuation);
        if (objG == a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("initFixData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
            return objG;
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("initFixData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        return f0Var;
    }

    public final void I3() {
        SnsMethodCalculate.markStartTimeMs("loadData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        if (this.f152784p) {
            m2.j("MicroMsg.SnsStarListDataUIC", "loadData but is finish", null);
            SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        } else if (this.f152786r) {
            m2.j("MicroMsg.SnsStarListDataUIC", "loadData and is loading data", null);
            SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        } else {
            this.f152786r = true;
            e.launch$default(this, null, null, new a4(this, null), 3, null);
            SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        this.f152779h = getIntent().getBooleanExtra("KEY_IS_SELF", false);
        String stringExtra = getIntent().getStringExtra("KEY_USER_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f152780i = stringExtra;
        I3();
        this.f152787s.alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        this.f152787s.dead();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
    }
}
