package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class h6 extends UIComponent {

    /* renamed from: d */
    public final String f142364d;

    /* renamed from: e */
    public String f142365e;

    /* renamed from: f */
    public String f142366f;

    /* renamed from: g */
    public lh4 f142367g;

    /* renamed from: h */
    public di5.p f142368h;

    /* renamed from: i */
    public di5.l f142369i;

    /* renamed from: m */
    public final LinkedList f142370m;

    /* renamed from: n */
    public d74.c f142371n;

    /* renamed from: o */
    public boolean f142372o;

    /* renamed from: p */
    public boolean f142373p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142364d = "MicroMsg.Mv.MusicMvPreviewBgUIC";
        this.f142370m = new LinkedList();
        this.f142372o = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00a3 A[LOOP:0: B:81:0x005a->B:108:0x00a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ac A[EDGE_INSN: B:121:0x00ac->B:110:0x00ac BREAK  A[LOOP:0: B:81:0x005a->B:108:0x00a3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(int r16, xa3.b r17) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.h6.B3(int, xa3.b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x007e A[Catch: all -> 0x0445, TryCatch #0 {, blocks: (B:157:0x0003, B:159:0x000b, B:161:0x001a, B:163:0x0023, B:165:0x0029, B:167:0x002f, B:181:0x005e, B:183:0x0066, B:185:0x006c, B:187:0x0072, B:189:0x0078, B:191:0x007e, B:192:0x0083, B:194:0x0089, B:196:0x0091, B:198:0x00a0, B:199:0x00a7, B:201:0x00ad, B:203:0x00c1, B:205:0x00c7, B:207:0x00cd, B:209:0x00d5, B:212:0x0117, B:215:0x0142, B:218:0x0152, B:221:0x015c, B:223:0x017c, B:225:0x0182, B:227:0x018a, B:229:0x0194, B:231:0x01be, B:232:0x01c2, B:235:0x0226, B:239:0x0261, B:241:0x0285, B:250:0x0296, B:251:0x029b, B:253:0x02a1, B:255:0x02b1, B:257:0x02b7, B:259:0x02bd, B:261:0x02c5, B:264:0x02eb, B:267:0x0314, B:268:0x0354, B:270:0x0358, B:272:0x039a, B:273:0x039e, B:275:0x03b5, B:276:0x03b9, B:279:0x041b, B:280:0x041f, B:172:0x003e, B:174:0x0044, B:176:0x004c, B:178:0x0052, B:180:0x0058, B:281:0x0420, B:282:0x0441), top: B:288:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0314 A[Catch: all -> 0x0445, TryCatch #0 {, blocks: (B:157:0x0003, B:159:0x000b, B:161:0x001a, B:163:0x0023, B:165:0x0029, B:167:0x002f, B:181:0x005e, B:183:0x0066, B:185:0x006c, B:187:0x0072, B:189:0x0078, B:191:0x007e, B:192:0x0083, B:194:0x0089, B:196:0x0091, B:198:0x00a0, B:199:0x00a7, B:201:0x00ad, B:203:0x00c1, B:205:0x00c7, B:207:0x00cd, B:209:0x00d5, B:212:0x0117, B:215:0x0142, B:218:0x0152, B:221:0x015c, B:223:0x017c, B:225:0x0182, B:227:0x018a, B:229:0x0194, B:231:0x01be, B:232:0x01c2, B:235:0x0226, B:239:0x0261, B:241:0x0285, B:250:0x0296, B:251:0x029b, B:253:0x02a1, B:255:0x02b1, B:257:0x02b7, B:259:0x02bd, B:261:0x02c5, B:264:0x02eb, B:267:0x0314, B:268:0x0354, B:270:0x0358, B:272:0x039a, B:273:0x039e, B:275:0x03b5, B:276:0x03b9, B:279:0x041b, B:280:0x041f, B:172:0x003e, B:174:0x0044, B:176:0x004c, B:178:0x0052, B:180:0x0058, B:281:0x0420, B:282:0x0441), top: B:288:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0358 A[Catch: all -> 0x0445, TryCatch #0 {, blocks: (B:157:0x0003, B:159:0x000b, B:161:0x001a, B:163:0x0023, B:165:0x0029, B:167:0x002f, B:181:0x005e, B:183:0x0066, B:185:0x006c, B:187:0x0072, B:189:0x0078, B:191:0x007e, B:192:0x0083, B:194:0x0089, B:196:0x0091, B:198:0x00a0, B:199:0x00a7, B:201:0x00ad, B:203:0x00c1, B:205:0x00c7, B:207:0x00cd, B:209:0x00d5, B:212:0x0117, B:215:0x0142, B:218:0x0152, B:221:0x015c, B:223:0x017c, B:225:0x0182, B:227:0x018a, B:229:0x0194, B:231:0x01be, B:232:0x01c2, B:235:0x0226, B:239:0x0261, B:241:0x0285, B:250:0x0296, B:251:0x029b, B:253:0x02a1, B:255:0x02b1, B:257:0x02b7, B:259:0x02bd, B:261:0x02c5, B:264:0x02eb, B:267:0x0314, B:268:0x0354, B:270:0x0358, B:272:0x039a, B:273:0x039e, B:275:0x03b5, B:276:0x03b9, B:279:0x041b, B:280:0x041f, B:172:0x003e, B:174:0x0044, B:176:0x004c, B:178:0x0052, B:180:0x0058, B:281:0x0420, B:282:0x0441), top: B:288:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0412  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.LinkedList C3() {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.h6.C3():java.util.LinkedList");
    }

    public final void D3(e8 e8Var) {
        ImageView imageView = (ImageView) getActivity().findViewById(R.id.aaq);
        b6 b6Var = new b6(this, imageView, e8Var);
        String str = this.f142365e;
        String str2 = this.f142364d;
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "initBgCover thumbPath:" + this.f142365e, null);
            wu0.f fVar = new wu0.f();
            fVar.f417280a = true;
            fVar.f417288i = 1;
            vu0.a.b().i(str, imageView, fVar.a(), b6Var);
            return;
        }
        String str3 = this.f142366f;
        if (str3 != null) {
            da3.i1 i1Var = da3.i1.f209471a;
            StringBuilder sb6 = new StringBuilder("thumb_");
            byte[] bytes = str3.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            sb6.append(rj.k.g(bytes));
            String strO = new com.tencent.mm.vfs.r6(i1Var.b(sb6.toString())).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            com.tencent.mm.sdk.platformtools.m2.j(str2, "initBgCover url:" + str3 + " fullPath:" + strO, null);
            wu0.f fVar2 = new wu0.f();
            fVar2.f417285f = strO;
            fVar2.f417281b = true;
            fVar2.f417280a = true;
            vu0.a.b().i(str3, imageView, fVar2.a(), b6Var);
        }
    }

    public final void E3(d74.u listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        FrameLayout frameLayout = (FrameLayout) getActivity().findViewById(R.id.aap);
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new g6(this, frameLayout, listener, null), 2, null);
    }

    public final void F3(long j16) {
        LinkedList linkedList = this.f142370m;
        ji5.k kVarL = ji5.p.l(0, linkedList.size() - 1);
        ArrayList<x64.f> arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add((x64.f) linkedList.get(((ph5.x0) it).b()));
        }
        long j17 = 0;
        for (x64.f fVar : arrayList) {
            fVar.f342878n = j17;
            j17 += fVar.f342879o;
        }
        x64.f fVar2 = (x64.f) linkedList.getLast();
        fVar2.f342878n = j17;
        fVar2.f342879o = j16;
    }

    public final void G3(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f142364d, "seekToTime: " + j16, null);
        d74.c cVar = this.f142371n;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).d(j16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getIntent().getBooleanExtra("key_seek_to_start", false)) {
            ca3.t.g().a().c(0);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        d74.c cVar = this.f142371n;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).b();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null || !intent.getBooleanExtra("key_seek_to_start", false)) {
            return;
        }
        ca3.t.g().a().c(0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        this.f142373p = true;
        d74.c cVar = this.f142371n;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).a();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f142373p) {
            d74.c cVar = this.f142371n;
            if (cVar != null) {
                ((MultiMediaEffectVideoLayout) cVar).f();
            }
            this.f142373p = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        d74.c cVar = this.f142371n;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).f();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        d74.c cVar = this.f142371n;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).g();
        }
    }
}
