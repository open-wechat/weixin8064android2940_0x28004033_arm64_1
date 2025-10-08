package io3;

import android.util.Pair;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f271757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageWordScanDetailEngine f271758f;

    public d(ImageWordScanDetailEngine imageWordScanDetailEngine, String str, j jVar) {
        this.f271758f = imageWordScanDetailEngine;
        this.f271756d = str;
        this.f271757e = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f271758f.f150646e.setValue(new Pair(this.f271756d, this.f271757e));
    }
}
