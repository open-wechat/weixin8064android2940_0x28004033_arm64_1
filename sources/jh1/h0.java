package jh1;

/* loaded from: classes7.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final i0 a(com.tencent.wechat.aff.affroam.z error) {
        kotlin.jvm.internal.o.g(error, "error");
        switch (error) {
            case AFFROAM_ERROR_OK:
                return i0.f279969f;
            case AFFROAM_ERROR_GENERAL:
                return i0.f279970g;
            case AFFROAM_ERROR_ALREADY_RUNNING:
                return i0.f279971h;
            case AFFROAM_ERROR_FILE_ERROR:
                return i0.f279972i;
            case AFFROAM_ERROR_DISK_FULL:
                return i0.f279973m;
            case AFFROAM_ERROR_DISK_NOT_FOUND:
                return i0.f279974n;
            case AFFROAM_ERROR_WRONG_STATE:
                return i0.f279975o;
            case AFFROAM_ERROR_CANNOT_CONNECT:
                return i0.f279976p;
            case AFFROAM_ERROR_LOCKED:
                return i0.f279977q;
            case AFFROAM_ERROR_ALREADY_DELETED:
                return i0.f279978r;
            case AFFROAM_ERROR_STUB_IOS_USED:
                return i0.f279979s;
            case AFFROAM_ERROR_NEWER_VERSION_REQUIRED_BY_PKG:
                throw new oh5.k(null, 1, null);
            default:
                throw new oh5.j();
        }
    }
}
