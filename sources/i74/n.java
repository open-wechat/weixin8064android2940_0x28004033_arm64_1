package i74;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.e1;

/* loaded from: classes9.dex */
public final class n implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingAudioPushConfigLogic f268117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f268118b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f268119c;

    public n(TingAudioPushConfigLogic tingAudioPushConfigLogic, boolean z16, e1 e1Var) {
        this.f268117a = tingAudioPushConfigLogic;
        this.f268118b = z16;
        this.f268119c = e1Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        byte[] bArr = bVar != null ? bVar.f439714c : null;
        boolean z16 = this.f268118b;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268117a;
        if (bArr != null) {
            m2.j(tingAudioPushConfigLogic.f164643a, "ImageLoader net download finish: url = %s outdoor " + z16, str);
        }
        String str2 = tingAudioPushConfigLogic.f164643a;
        StringBuilder sb6 = new StringBuilder("ImageLoader getImage finish: url = ");
        sb6.append(str);
        sb6.append(", width = ");
        sb6.append((bVar == null || (bitmap2 = bVar.f439715d) == null) ? null : Integer.valueOf(bitmap2.getWidth()));
        sb6.append(", height = ");
        sb6.append((bVar == null || (bitmap = bVar.f439715d) == null) ? null : Integer.valueOf(bitmap.getHeight()));
        sb6.append(" outdoor ");
        sb6.append(z16);
        m2.j(str2, sb6.toString(), null);
        ah0.v.V(new m(tingAudioPushConfigLogic, this.f268119c, bVar));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
