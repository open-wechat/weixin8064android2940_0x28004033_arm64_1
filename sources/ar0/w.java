package ar0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes6.dex */
public final class w extends th5.a implements q0 {
    public w(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        if (th6 instanceof CancellationException) {
            m2.e("MaterialImportPreviewFragment", "scope cancelled", null);
        } else {
            m2.e("MaterialImportPreviewFragment", "scope throwable", th6);
        }
    }
}
