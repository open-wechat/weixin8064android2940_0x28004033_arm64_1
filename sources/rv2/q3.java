package rv2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;

/* loaded from: classes10.dex */
public class q3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameVideoDownloadUI f349933e;

    public q3(GameVideoDownloadUI gameVideoDownloadUI, String str) {
        this.f349933e = gameVideoDownloadUI;
        this.f349932d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = GameVideoDownloadUI.f131641t;
        this.f349933e.K6(this.f349932d);
    }
}
