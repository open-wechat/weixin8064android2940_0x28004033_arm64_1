package ho0;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f263587a;

    /* renamed from: b, reason: collision with root package name */
    public int f263588b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f263589c;

    public r0(p0 audioRecordListener) {
        kotlin.jvm.internal.o.g(audioRecordListener, "audioRecordListener");
        this.f263587a = audioRecordListener;
        this.f263588b = 5000;
        this.f263589c = new CopyOnWriteArrayList();
    }
}
