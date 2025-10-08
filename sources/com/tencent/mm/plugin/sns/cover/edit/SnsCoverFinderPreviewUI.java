package com.tencent.mm.plugin.sns.cover.edit;

import ah0.v;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.v4;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.a8;
import iw3.f;
import java.util.LinkedList;
import kotlin.Metadata;
import kw3.b;
import oh5.l;
import p55.d;
import ph5.b1;
import pp2.i9;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/edit/SnsCoverFinderPreviewUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes4.dex */
public final class SnsCoverFinderPreviewUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public AbsSnsBackPreview f154182e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        return R.layout.f44804a35;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LinkedList<FinderMedia> media;
        FinderMedia first;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("setWindowStyle", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        s63.d.f352260a = true;
        getWindow().setFormat(-3);
        SnsMethodCalculate.markEndTimeMs("setWindowStyle", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("SELECT_OBJECT");
        int intExtra = getIntent().getIntExtra("SELECT_TAB_TYPE", 0);
        int intExtra2 = getIntent().getIntExtra("KEY_ENTER_SOURCE", 0);
        if (byteArrayExtra == null) {
            m2.e("MicroMsg.SnsCoverFinderPreviewUI", "finderObj bytes == null", null);
            finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
            return;
        }
        FinderObject finderObject = new FinderObject();
        finderObject.parseFrom(byteArrayExtra);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        int i16 = (objectDesc == null || (media = objectDesc.getMedia()) == null || (first = media.getFirst()) == null || first.getMediaType() != 4) ? false : true ? 3 : 4;
        this.f154182e = nw3.a.f314871a.a(this, i16);
        ((ViewGroup) findViewById(R.id.fwq)).addView(this.f154182e, 0);
        IAbsSnsBackPreview iAbsSnsBackPreview = this.f154182e;
        f fVar = iAbsSnsBackPreview instanceof f ? (f) iAbsSnsBackPreview : null;
        if (fVar != null) {
            fVar.loadFinderObject(finderObject);
        }
        findViewById(R.id.ckw).setOnClickListener(new kw3.a(this));
        View viewFindViewById = findViewById(R.id.ckx);
        viewFindViewById.setOnClickListener(new b(this, finderObject, i16, intExtra2, intExtra));
        ((a8) ((i9) n0.c(i9.class))).getClass();
        v4.Z(v4.f97129a, this, viewFindViewById, "friend_circle_cover_preview", b1.d(new l("feed_id", v.t(finderObject.getId()))), false, 16, null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        super.onDestroy();
        AbsSnsBackPreview absSnsBackPreview = this.f154182e;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.onDestroy();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        super.onPause();
        AbsSnsBackPreview absSnsBackPreview = this.f154182e;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.onPause();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
        super.onResume();
        AbsSnsBackPreview absSnsBackPreview = this.f154182e;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.onResume();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI");
    }
}
