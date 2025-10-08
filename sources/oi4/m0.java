package oi4;

import android.content.Intent;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320040d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f320040d.getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        Object objA = m45.d.a(intent, "ui_status");
        if (kotlin.jvm.internal.m0.f(objA, 2)) {
            return (di5.p) objA;
        }
        return null;
    }
}
