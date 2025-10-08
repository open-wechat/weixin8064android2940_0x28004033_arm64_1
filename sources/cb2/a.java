package cb2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f21736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f21737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Bitmap bitmap, f fVar) {
        super(0);
        this.f21736d = bitmap;
        this.f21737e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f21736d;
        if (bitmap != null) {
            f fVar = this.f21737e;
            fVar.f21745x.f379818g.setImageDrawable(new BitmapDrawable(fVar.getContext().getResources(), bitmap));
            fVar.getPluginAbility().Y().A(bitmap);
        } else {
            m2.j("MicroMsg.LiveCoreAnchor", "fillAudioModeView resource is null!", null);
        }
        return f0.f319900a;
    }
}
