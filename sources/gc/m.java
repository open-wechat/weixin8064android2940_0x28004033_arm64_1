package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f237208e;

    public m(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, int i16) {
        this.f237207d = wxaLiteAppWidgetAdapter;
        this.f237208e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f237207d.f(this.f237208e);
    }
}
