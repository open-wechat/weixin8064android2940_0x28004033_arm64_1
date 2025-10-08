package io3;

import android.util.Pair;
import androidx.lifecycle.k0;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import rd5.t0;

/* loaded from: classes4.dex */
public class a implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageWordScanDetailEngine f271748d;

    public a(ImageWordScanDetailEngine imageWordScanDetailEngine) {
        this.f271748d = imageWordScanDetailEngine;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            ImageWordScanDetailEngine imageWordScanDetailEngine = this.f271748d;
            String str = (String) pair.first;
            j jVar = (j) pair.second;
            imageWordScanDetailEngine.getClass();
            if (str == null || jVar == null) {
                return;
            }
            ((t0) t0.f344539d).h(new f(imageWordScanDetailEngine, str, jVar), "WordDetectThread");
        }
    }
}
