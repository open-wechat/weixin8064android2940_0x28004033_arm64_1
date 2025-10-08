package eb3;

import android.content.Intent;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;
import xa3.g0;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f220071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvFreeMakerPreviewUI f220072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(r3 r3Var, MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI) {
        super(0);
        this.f220071d = r3Var;
        this.f220072e = musicMvFreeMakerPreviewUI;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        this.f220071d.dismiss();
        MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI = this.f220072e;
        Intent intent = new Intent(musicMvFreeMakerPreviewUI, (Class<?>) MusicMvPostUI.class);
        intent.putExtra("key_track_data", musicMvFreeMakerPreviewUI.f142079f.toByteArray());
        ah0.v.g(intent, musicMvFreeMakerPreviewUI.getIntent(), "key_mv_from_scene", 0);
        musicMvFreeMakerPreviewUI.f142080g = true;
        musicMvFreeMakerPreviewUI.startActivityForResult(intent, 7);
        MvCreateActionStruct mvCreateActionStructC = g0.f421913a.c();
        mvCreateActionStructC.f56575k = 7L;
        mvCreateActionStructC.G = 0;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        return f0.f319900a;
    }
}
