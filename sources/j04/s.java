package j04;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import wq4.nu2;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f275470d;

    /* renamed from: e */
    public final /* synthetic */ f2 f275471e;

    /* renamed from: f */
    public final /* synthetic */ x f275472f;

    public s(g0 g0Var, f2 f2Var, x xVar) {
        this.f275470d = g0Var;
        this.f275471e = f2Var;
        this.f275472f = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList;
        String str8;
        String str9;
        String str10;
        String str11;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f275470d;
        g0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMOnGridMediaClickListener", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        i iVar = g0Var.f275422r;
        SnsMethodCalculate.markEndTimeMs("getMOnGridMediaClickListener", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        if (iVar != null) {
            View itemView = this.f275472f.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            String str12 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$4";
            SnsMethodCalculate.markStartTimeMs("onGridMediaItemClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$4");
            f2 itemData = this.f275471e;
            kotlin.jvm.internal.o.g(itemData, "itemData");
            int i16 = itemData.a().localid;
            String Id = itemData.b().f408099d;
            kotlin.jvm.internal.o.f(Id, "Id");
            int i17 = SnsAlbumPickerUI.I;
            String str13 = "access$enterPreviewSnsAlbumItem";
            String str14 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI";
            SnsMethodCalculate.markStartTimeMs("access$enterPreviewSnsAlbumItem", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsAlbumPickerUI snsAlbumPickerUI = ((k1) iVar).f275442a;
            snsAlbumPickerUI.getClass();
            String str15 = "enterPreviewSnsAlbumItem";
            SnsMethodCalculate.markStartTimeMs("enterPreviewSnsAlbumItem", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            d6 d6Var = snsAlbumPickerUI.f160209i;
            if (d6Var != null) {
                str2 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1";
                String str16 = snsAlbumPickerUI.f160211n;
                g0 g0VarW6 = snsAlbumPickerUI.W6();
                g0VarW6.getClass();
                str = "onClick";
                String str17 = "makeGalleryItems";
                SnsMethodCalculate.markStartTimeMs("makeGalleryItems", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                str3 = "onGridMediaItemClick";
                ArrayList arrayList3 = new ArrayList();
                for (f2 f2Var : g0VarW6.J()) {
                    String str18 = str12;
                    String str19 = str13;
                    if (g0VarW6.L().e(f2Var) || g0VarW6.L().d(f2Var)) {
                        str8 = str17;
                        str9 = str16;
                        str10 = str14;
                        str11 = str15;
                    } else {
                        int i18 = f2Var.a().localid;
                        str10 = str14;
                        nu2 nu2Var = new nu2();
                        str11 = str15;
                        nu2Var.f406016d = f2Var.b();
                        str8 = str17;
                        str9 = str16;
                        nu2Var.f406017e = r2.i("sns_table_", i18);
                        nu2Var.f406018f = f2Var.a().getCreateTime();
                        nu2Var.f406019g = f2Var.a().getTimeLine().ContentObj.f408750h.indexOf(f2Var.b());
                        arrayList3.add(nu2Var);
                        if (kotlin.jvm.internal.o.b(nu2Var.f406016d.f408099d, Id)) {
                            int size = arrayList3.size() - 1;
                            SnsMethodCalculate.markStartTimeMs("setFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
                            h0 h0VarW = g0VarW6.w();
                            h0VarW.getClass();
                            SnsMethodCalculate.markStartTimeMs("setMFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
                            h0VarW.f275435d = size;
                            SnsMethodCalculate.markEndTimeMs("setMFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
                            SnsMethodCalculate.markEndTimeMs("setFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
                        }
                        SnsMethodCalculate.markStartTimeMs("getMObjIdMediaInfoMap", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                        Map map = (Map) ((oh5.n) g0VarW6.f275418n).getValue();
                        SnsMethodCalculate.markEndTimeMs("getMObjIdMediaInfoMap", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                        String Id2 = f2Var.b().f408099d;
                        kotlin.jvm.internal.o.f(Id2, "Id");
                        map.put(Id2, f2Var);
                    }
                    str13 = str19;
                    str12 = str18;
                    str14 = str10;
                    str15 = str11;
                    str16 = str9;
                    str17 = str8;
                }
                str4 = str12;
                str5 = str13;
                str6 = str14;
                str7 = str15;
                ArrayList arrayList4 = new ArrayList(arrayList3);
                SnsMethodCalculate.markEndTimeMs(str17, "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                d6Var.s(str16, arrayList4);
            } else {
                str3 = "onGridMediaItemClick";
                str4 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$4";
                str = "onClick";
                str2 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1";
                str5 = "access$enterPreviewSnsAlbumItem";
                str6 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI";
                str7 = "enterPreviewSnsAlbumItem";
            }
            Intent intent = new Intent(snsAlbumPickerUI, (Class<?>) SnsAlbumPickerPreviewUI.class);
            intent.putExtra("sns_gallery_userName", snsAlbumPickerUI.f160211n);
            intent.putExtra("sns_gallery_is_self", true);
            intent.putExtra("sns_gallery_localId", i16);
            intent.putExtra("sns_source", 0);
            intent.putExtra("sns_video_scene", 3);
            intent.putExtra("key_from_scene", 5);
            intent.putExtra("sns_gallery_limit_seq", snsAlbumPickerUI.W6().v());
            intent.putExtra("sns_album_select_limit_count", snsAlbumPickerUI.f160206f);
            g0 g0VarW62 = snsAlbumPickerUI.W6();
            g0VarW62.getClass();
            SnsMethodCalculate.markStartTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
            h0 h0VarW2 = g0VarW62.w();
            h0VarW2.getClass();
            SnsMethodCalculate.markStartTimeMs("getMFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
            int i19 = h0VarW2.f275435d;
            SnsMethodCalculate.markEndTimeMs("getMFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
            SnsMethodCalculate.markEndTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
            intent.putExtra("sns_gallery_position", i19);
            g0 g0VarW63 = snsAlbumPickerUI.W6();
            g0VarW63.getClass();
            SnsMethodCalculate.markStartTimeMs("getSelectMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            if (g0VarW63.M().isEmpty()) {
                arrayList = new ArrayList();
                SnsMethodCalculate.markEndTimeMs("getSelectMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            } else {
                ArrayList arrayList5 = new ArrayList();
                Iterator it = g0VarW63.M().iterator();
                while (it.hasNext()) {
                    arrayList5.add(((f2) it.next()).b().f408099d);
                }
                SnsMethodCalculate.markEndTimeMs("getSelectMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                arrayList = arrayList5;
            }
            intent.putExtra("sns_album_select_mediaobj_id_list", arrayList);
            intent.putExtra("album_show_source_type", snsAlbumPickerUI.f160213p);
            snsAlbumPickerUI.startActivityForResult(intent, 8);
            String str20 = str6;
            SnsMethodCalculate.markEndTimeMs(str7, str20);
            SnsMethodCalculate.markEndTimeMs(str5, str20);
            SnsMethodCalculate.markEndTimeMs(str3, str4);
        } else {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1";
        }
        String str21 = str;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$1", "android/view/View$OnClickListener", str21, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str21, str2);
    }
}
