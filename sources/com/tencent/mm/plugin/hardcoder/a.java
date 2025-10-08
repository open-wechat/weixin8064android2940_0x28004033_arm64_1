package com.tencent.mm.plugin.hardcoder;

import android.util.Pair;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.hardcoder.o;
import com.tencent.mm.hardcoder.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes7.dex */
public class a implements o, r {

    /* renamed from: d */
    public static String f133786d;

    /* renamed from: e */
    public static Long f133787e;

    /* renamed from: f */
    public static boolean f133788f;

    /* renamed from: g */
    public static a f133789g;

    /* renamed from: a */
    public final ArrayList f133790a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f133791b = new ArrayList();

    /* renamed from: c */
    public final IListener f133792c;

    public a() {
        final b0 b0Var = b0.f50648d;
        this.f133792c = new IListener<CoreAccountInitializationNotifiedEvent>(b0Var) { // from class: com.tencent.mm.plugin.hardcoder.HardCoderReporterImpl$1
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((CoreAccountInitializationNotifiedEvent) iEvent) instanceof CoreAccountInitializationNotifiedEvent) {
                    dead();
                    a aVar = this.f133785d;
                    if (!aVar.f133790a.isEmpty()) {
                        ArrayList arrayList = aVar.f133790a;
                        ArrayList arrayList2 = (ArrayList) arrayList.clone();
                        arrayList.clear();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            g0.INSTANCE.c(((Integer) pair.first).intValue(), (Object[]) pair.second);
                        }
                    }
                    ArrayList arrayList3 = aVar.f133791b;
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                        arrayList3.clear();
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            Object[] objArr = (Object[]) it5.next();
                            if (objArr.length >= 4) {
                                g0.INSTANCE.idkeyStat(((Long) objArr[0]).longValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), ((Boolean) objArr[3]).booleanValue());
                            }
                        }
                    }
                }
                return false;
            }
        };
    }

    public final void a(int i16, Object... objArr) {
        if (!a3.q()) {
            g0.INSTANCE.c(i16, objArr);
        } else {
            if (j1.b().f345558p) {
                g0.INSTANCE.c(i16, objArr);
                return;
            }
            m2.s("MicroMsg.HardCoderReporterImpl", "kvStat accountNotInitialReady!", null);
            this.f133792c.alive();
            this.f133790a.add(new Pair(Integer.valueOf(i16), objArr));
        }
    }
}
