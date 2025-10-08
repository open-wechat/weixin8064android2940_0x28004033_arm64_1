package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class ar extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f125772d;

    /* renamed from: e */
    public final /* synthetic */ dr f125773e;

    /* renamed from: f */
    public final /* synthetic */ View f125774f;

    /* renamed from: g */
    public final /* synthetic */ String f125775g;

    /* renamed from: h */
    public final /* synthetic */ boolean f125776h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(String str, dr drVar, View view, String str2, boolean z16) {
        super(0);
        this.f125772d = str;
        this.f125773e = drVar;
        this.f125774f = view;
        this.f125775g = str2;
        this.f125776h = z16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "trigger " + this.f125772d, null);
        ConcurrentHashMap concurrentHashMap = this.f125773e.f126139d;
        String str = this.f125772d;
        concurrentHashMap.put(str, new zq(this.f125774f, new ek0.b(str, System.currentTimeMillis(), this.f125775g, 1L, new RectF(), 0L, false, "", "", 0, "", "")));
        ArrayList arrayList = this.f125773e.f126140e;
        String str2 = this.f125772d;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (str2.compareTo((String) it.next()) > 0) {
                break;
            }
            i16++;
        }
        if (i16 == -1) {
            this.f125773e.f126140e.add(this.f125772d);
        } else {
            this.f125773e.f126140e.add(i16, this.f125772d);
        }
        if (!this.f125773e.f126144i) {
            this.f125773e.f126144i = true;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "start trigger", null);
            dr drVar = this.f125773e;
            long j16 = this.f125776h ? 700L : 0L;
            drVar.getClass();
            br brVar = new br(drVar);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(brVar, j16);
        }
        return oh5.f0.f319900a;
    }
}
