package hl2;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f263159d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = ((FinderCommentInfo) obj).getUsername();
        return username == null ? "" : username;
    }
}
