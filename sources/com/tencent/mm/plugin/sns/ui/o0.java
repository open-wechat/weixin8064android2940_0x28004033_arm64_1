package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class o0 extends w {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArtistUI f160058e;

    public o0(ArtistUI artistUI) {
        this.f160058e = artistUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w
    public void a(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.ArtistUI$4");
        Intent intent = new Intent();
        intent.putExtra("sns_gallery_is_artist", true);
        intent.putExtra("sns_gallery_position", i16);
        int i17 = ArtistUI.f156474s;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        ArtistUI artistUI = this.f160058e;
        String str2 = artistUI.f156478h;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        intent.putExtra("sns_gallery_artist_lan", str2);
        intent.putExtra("sns_gallery_showtype", 2);
        intent.putExtra("key_from_scene", 6);
        intent.setClass(artistUI, ArtistBrowseUI.class);
        ArtistUI artistUI2 = this.f160058e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(artistUI2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistUI$4", "onPhotoClick", "(Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        artistUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(artistUI2, "com/tencent/mm/plugin/sns/ui/ArtistUI$4", "onPhotoClick", "(Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.ArtistUI$4");
    }
}
