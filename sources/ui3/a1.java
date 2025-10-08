package ui3;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.plugin.parent.MediaTabCameraKitPluginLayout;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaTabCameraKitPluginLayout f373089d;

    public a1(MediaTabCameraKitPluginLayout mediaTabCameraKitPluginLayout) {
        this.f373089d = mediaTabCameraKitPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onRequestPermissionsResult: click cancel", null);
        dialogInterface.dismiss();
        Context context = this.f373089d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        g15.a aVar = ((MMRecordUI) context).f195530e;
        if (aVar != null) {
            nt2.f fVar = (nt2.f) aVar;
            AppCompatActivity activity = fVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ArrayList arrayList = ((nt2.o) d05.z.f207384a.a(activity).a(nt2.o.class)).f314632f;
            int size = arrayList.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size) {
                    i17 = -1;
                    break;
                }
                Object obj = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                if (((Number) ((oh5.l) obj).f319907d).intValue() == 1) {
                    break;
                } else {
                    i17++;
                }
            }
            if (i17 != -1) {
                fVar.J3().setCurrentItem(i17, true);
            }
        }
    }
}
