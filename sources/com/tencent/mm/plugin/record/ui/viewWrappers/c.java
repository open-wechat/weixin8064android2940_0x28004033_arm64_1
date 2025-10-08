package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.record.ui.RecordMsgImageUI;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIFav;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIRecord;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigNewRecordDetail;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.media.MediaGalleryContainerUI;
import d05.j0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import sn0.g0;
import vz1.o1;

/* loaded from: classes7.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f146287d;

    public c(m mVar) {
        this.f146287d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        Bundle bundleExtra;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rh3.b bVar = (rh3.b) view.getTag();
        i8 i8VarCh = g0.ch(bVar.f345990k, bVar.f345982c);
        if (i8VarCh != null) {
            if (((fn.e) ((iz4.e) n0.c(iz4.e.class))).Ia(view.getContext(), i8VarCh.G, bVar.f345980a.M)) {
                ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        int i16 = bVar.f345984e;
        m mVar = this.f146287d;
        if (i16 == 0) {
            Intent intent = new Intent(view.getContext(), (Class<?>) RecordMsgImageUI.class);
            oy1.e eVar = (oy1.e) ((e0) n0.c(e0.class));
            if (eVar.Ta(new RepairerConfigMediaGalleryUIRecord()) == 1 && eVar.Ta(new RepairerConfigNewRecordDetail()) == 1) {
                intent = new Intent(view.getContext(), (Class<?>) MediaGalleryContainerUI.class);
                m.c(mVar, intent, view);
                j0.a(intent, h25.h.class);
            }
            intent.putExtra("message_id", bVar.f345982c);
            intent.putExtra("message_talker", bVar.f345990k);
            intent.putExtra("record_data_id", bVar.f345980a.T);
            intent.putExtra("record_xml", bVar.f345983d);
            intent.putExtra("from_scene", mVar.f146325h);
            intent.putExtra("chatTypeForAppbrand", mVar.f146324g);
            if ((view.getContext() instanceof Activity) && ((Activity) view.getContext()).getIntent() != null && (bundleExtra = ((Activity) view.getContext()).getIntent().getBundleExtra("_stat_obj")) != null) {
                intent.putExtra("_stat_obj", bundleExtra);
            }
            Context context = view.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (i16 == 1) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_detail_info_id", bVar.f345981b.field_localId);
            intent2.putExtra("key_detail_data_id", bVar.f345980a.T);
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMediaGalleryUIFav()) == 1) {
                Intent intent3 = new Intent(view.getContext(), (Class<?>) MediaGalleryContainerUI.class);
                intent3.putExtras(intent2.getExtras());
                m.c(mVar, intent3, view);
                j0.a(intent3, f25.a.class);
                o1.D0(view.getContext(), "com.tencent.mm.ui.media.MediaGalleryContainerUI", intent3, 1, null);
            } else {
                o1.D0(view.getContext(), ".ui.FavImgGalleryUI", intent2, 1, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
