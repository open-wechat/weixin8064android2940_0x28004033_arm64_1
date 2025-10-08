package sr2;

import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoIPFlutterApi f358324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pr2.f f358325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f358326f;

    public j(VoIPFlutterApi voIPFlutterApi, pr2.f fVar, String str) {
        this.f358324d = voIPFlutterApi;
        this.f358325e = fVar;
        this.f358326f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f358324d.onError(this.f358325e.ordinal(), this.f358326f, i.f358323d);
    }
}
