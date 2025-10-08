package de2;

import android.hardware.camera2.CameraAccessException;
import com.tencent.mm.plugin.finder.live.plugin.s9;

/* loaded from: classes3.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k4 f210571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(k4 k4Var) {
        super(0);
        this.f210571d = k4Var;
    }

    @Override // di5.a
    public Object invoke() throws CameraAccessException {
        s9 s9Var = this.f210571d.f210434h;
        if (s9Var != null) {
            s9.C1(s9Var, false, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
