package io3;

import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import java.util.ArrayList;
import java.util.Iterator;
import rd5.t0;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f271762e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageWordScanDetailEngine f271763f;

    public f(ImageWordScanDetailEngine imageWordScanDetailEngine, String str, j jVar) {
        this.f271763f = imageWordScanDetailEngine;
        this.f271761d = str;
        this.f271762e = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = (ArrayList) this.f271763f.f150648g.remove(this.f271761d);
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            ((t0) t0.f344539d).B(new e(this, gVar));
        }
    }
}
