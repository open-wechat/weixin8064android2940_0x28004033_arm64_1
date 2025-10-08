package com.tencent.mm.ui.tools;

import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p1 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197326a;

    public p1(CropImageNewUI cropImageNewUI) {
        this.f197326a = cropImageNewUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        CropImageNewUI cropImageNewUI = this.f197326a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            int i17 = CropImageNewUI.f196775u;
            String stringExtra = cropImageNewUI.getIntent().getStringExtra("CropImage_ImgPath");
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.a(stringExtra, cropImageNewUI);
            return;
        }
        int i18 = CropImageNewUI.f196775u;
        String stringExtra2 = cropImageNewUI.getIntent().getStringExtra("CropImage_ImgPath");
        int intExtra = cropImageNewUI.getIntent().getIntExtra("CropImage_CompressType", 0);
        int intExtra2 = cropImageNewUI.getIntent().getIntExtra("CropImage_Msg_Id", -1);
        Intent intent = new Intent(cropImageNewUI, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_File_Name", stringExtra2);
        intent.putExtra("Retr_Msg_Id", intExtra2);
        intent.putExtra("Retr_Msg_Type", 0);
        intent.putExtra("Retr_Compress_Type", intExtra);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cropImageNewUI, arrayList.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "doRestransmitMsg", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cropImageNewUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(cropImageNewUI, "com/tencent/mm/ui/tools/CropImageNewUI", "doRestransmitMsg", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
