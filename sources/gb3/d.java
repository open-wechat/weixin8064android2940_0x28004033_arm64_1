package gb3;

import android.content.Context;
import com.tencent.mm.plugin.mv.ui.open.text_status.MusicMvView;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f237143d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvView f237144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, MusicMvView musicMvView) {
        super(0);
        this.f237143d = context;
        this.f237144e = musicMvView;
    }

    @Override // di5.a
    public Object invoke() {
        return new c(this.f237143d, this.f237144e);
    }
}
