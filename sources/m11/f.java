package m11;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f301953d;

    public f(String str) {
        this.f301953d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(a3.f181960a, "\u72b6\u6001\u8868\u60c5\u9762\u677f\u9884\u4e0b\u53d1\u7ed3\u679c: " + this.f301953d, 0).show();
    }
}
