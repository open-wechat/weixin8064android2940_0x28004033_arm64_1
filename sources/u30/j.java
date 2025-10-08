package u30;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigC2CSendKeepUserCommentInExifInfo;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f369228d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(qy1.d.g().c(new RepairerConfigC2CSendKeepUserCommentInExifInfo()) == 1);
    }
}
