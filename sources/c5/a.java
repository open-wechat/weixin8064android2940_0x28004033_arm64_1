package c5;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f19561a;

    /* renamed from: b, reason: collision with root package name */
    public final h f19562b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f19563c;

    /* renamed from: d, reason: collision with root package name */
    public final File f19564d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f19565e = false;

    /* renamed from: f, reason: collision with root package name */
    public b[] f19566f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f19567g;

    public a(AssetManager assetManager, Executor executor, h hVar, String str, String str2, String str3, File file) {
        byte[] bArr;
        this.f19561a = executor;
        this.f19562b = hVar;
        this.f19564d = file;
        switch (Build.VERSION.SDK_INT) {
            case 24:
            case 25:
                bArr = o.f19598e;
                break;
            case 26:
                bArr = o.f19597d;
                break;
            case 27:
                bArr = o.f19596c;
                break;
            case 28:
            case 29:
            case 30:
                bArr = o.f19595b;
                break;
            case 31:
                bArr = o.f19594a;
                break;
            default:
                bArr = null;
                break;
        }
        this.f19563c = bArr;
    }

    public final void a(final int i16, final Object obj) {
        this.f19561a.execute(new Runnable() { // from class: c5.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f19568d.f19562b.a(i16, obj);
            }
        });
    }
}
