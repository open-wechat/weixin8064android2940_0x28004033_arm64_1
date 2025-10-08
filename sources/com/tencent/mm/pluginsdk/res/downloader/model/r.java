package com.tencent.mm.pluginsdk.res.downloader.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f179404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f179405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179406f;

    public r(s sVar, List list, v vVar, String str) {
        this.f179404d = list;
        this.f179405e = vVar;
        this.f179406f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f179404d.iterator();
        while (it.hasNext()) {
            ((h) it.next()).getClass();
            boolean z16 = x8.f182599a;
            if ("CheckResUpdate".equals(this.f179405e.f179429f)) {
                l0 l0Var = j0.f179380a;
                boolean z17 = l0Var.f179387e;
                String str = this.f179406f;
                if (!(z17 ? ((ConcurrentHashMap) l0Var.f179384b.f179393b).containsKey(str) : false)) {
                    com.tencent.mm.pluginsdk.res.downloader.checkresupdate.c0.a(str);
                }
            }
        }
    }
}
