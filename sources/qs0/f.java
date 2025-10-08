package qs0;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import wq4.bb2;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Intent intent) {
        super(0);
        this.f339458d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f339458d.getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO");
        bb2 bb2Var = new bb2();
        if (byteArrayExtra != null) {
            try {
                bb2Var.parseFrom(byteArrayExtra);
                return bb2Var;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
