package be3;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(y yVar) {
        super(0);
        this.f14754d = yVar;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        ae3.g.f2712a.i(this.f14754d.getActivity(), 80003, "ERR_PALM_CAMERA_PREVIEW_SIZE_INTERRUPT", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        return oh5.f0.f319900a;
    }
}
