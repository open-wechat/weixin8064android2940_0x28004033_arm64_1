package com.tencent.mm.plugin.sns.ui.picker;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI;
import com.tencent.mm.plugin.sns.ui.SnsInfoFlip;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.oj;
import j04.a;
import j04.a1;
import j04.m0;
import j04.n0;
import j04.o0;
import j04.p0;
import j04.q0;
import j04.r0;
import j04.s0;
import j04.t0;
import j04.u0;
import j04.v0;
import j04.w0;
import j04.x0;
import j04.y0;
import j04.z0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.q84;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerPreviewUI;", "Lcom/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsAlbumPickerPreviewUI extends SnsBaseGalleryUI {

    /* renamed from: u1 */
    public static final /* synthetic */ int f160196u1 = 0;
    public final String S = "MicroMsg.SnsAlbumPickerPreviewUI";
    public final g T;
    public final g U;
    public final g V;
    public final g W;
    public final g X;
    public final g Y;
    public final g Z;

    /* renamed from: l1 */
    public int f160197l1;

    /* renamed from: p0 */
    public final g f160198p0;

    /* renamed from: p1 */
    public String f160199p1;

    /* renamed from: q1 */
    public boolean f160200q1;

    /* renamed from: r1 */
    public String f160201r1;

    /* renamed from: s1 */
    public int f160202s1;

    /* renamed from: t1 */
    public int f160203t1;

    /* renamed from: x0 */
    public int f160204x0;

    /* renamed from: y0 */
    public String f160205y0;

    public SnsAlbumPickerPreviewUI() {
        h.a(new v0(this));
        this.T = h.a(new y0(this));
        this.U = h.a(new z0(this));
        this.V = h.a(new u0(this));
        this.W = h.a(new s0(this));
        this.X = h.a(new x0(this));
        this.Y = h.a(new t0(this));
        this.Z = h.a(new w0(this));
        this.f160198p0 = h.a(a1.f275377d);
        this.f160205y0 = "";
        this.f160199p1 = "";
        this.f160201r1 = "--/--";
        this.f160202s1 = -1;
        this.f160203t1 = 10;
    }

    public static final /* synthetic */ ArrayList g7(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        SnsMethodCalculate.markStartTimeMs("access$getMSelectedMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        ArrayList arrayListL7 = snsAlbumPickerPreviewUI.l7();
        SnsMethodCalculate.markEndTimeMs("access$getMSelectedMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return arrayListL7;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void b6(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onUpdateTitle", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("getMPageTitleTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        TextView textView = (TextView) ((n) this.X).getValue();
        SnsMethodCalculate.markEndTimeMs("getMPageTitleTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (textView != null) {
            SnsMethodCalculate.markStartTimeMs("getCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            String str3 = this.f160201r1;
            SnsMethodCalculate.markEndTimeMs("getCurrentPageTitleText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            textView.setText(str3);
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateTitle", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return R.layout.c_v;
    }

    public final void h7(String mediaObjId, List mediaObjIdList) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("changeSelectState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        o.g(mediaObjId, "mediaObjId");
        o.g(mediaObjIdList, "mediaObjIdList");
        SnsMethodCalculate.markStartTimeMs("isMediaObjSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        boolean zContains = mediaObjIdList.contains(mediaObjId);
        SnsMethodCalculate.markEndTimeMs("isMediaObjSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        String str = this.S;
        if (zContains) {
            m2.j(str, "changeSelectState: unselect:".concat(mediaObjId), null);
            o7(false);
            p7(mediaObjId, false, mediaObjIdList);
            String strM7 = m7(l7().size());
            SnsMethodCalculate.markStartTimeMs("updateNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            Button buttonK7 = k7();
            if (buttonK7 != null) {
                buttonK7.setEnabled(true);
                buttonK7.setText(strM7);
            }
            SnsMethodCalculate.markEndTimeMs("updateNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        } else {
            if (mediaObjIdList.size() >= this.f160202s1) {
                m2.j(str, "changeSelectState: limit:" + this.f160202s1 + ", selected:" + mediaObjIdList.size(), null);
                a.f275375a.a(this, this.f160203t1, this.f160202s1);
                SnsMethodCalculate.markEndTimeMs("changeSelectState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
                return;
            }
            o7(true);
            p7(mediaObjId, true, mediaObjIdList);
            String strM72 = m7(l7().size());
            SnsMethodCalculate.markStartTimeMs("updateNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            Button buttonK72 = k7();
            if (buttonK72 != null) {
                buttonK72.setEnabled(true);
                buttonK72.setText(strM72);
            }
            SnsMethodCalculate.markEndTimeMs("updateNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        }
        SnsMethodCalculate.markEndTimeMs("changeSelectState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    public final RelativeLayout i7() {
        SnsMethodCalculate.markStartTimeMs("getMActionBarLayout", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        RelativeLayout relativeLayout = (RelativeLayout) ((n) this.W).getValue();
        SnsMethodCalculate.markEndTimeMs("getMActionBarLayout", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return relativeLayout;
    }

    public final RelativeLayout j7() {
        SnsMethodCalculate.markStartTimeMs("getMBottomBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        RelativeLayout relativeLayout = (RelativeLayout) ((n) this.V).getValue();
        SnsMethodCalculate.markEndTimeMs("getMBottomBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return relativeLayout;
    }

    public final Button k7() {
        SnsMethodCalculate.markStartTimeMs("getMNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        Button button = (Button) ((n) this.Z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return button;
    }

    public final ArrayList l7() {
        SnsMethodCalculate.markStartTimeMs("getMSelectedMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        ArrayList arrayList = (ArrayList) ((n) this.f160198p0).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSelectedMediaObjIdList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return arrayList;
    }

    public final String m7(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (i16 <= 0) {
            String string = getContext().getResources().getString(R.string.ww);
            o.f(string, "getString(...)");
            SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            return string;
        }
        String str = getContext().getResources().getString(R.string.ww) + '(' + i16 + '/' + this.f160202s1 + ')';
        SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return str;
    }

    public final void n7() {
        SnsMethodCalculate.markStartTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        m2.j(this.S, "goBack: selected=" + l7(), null);
        Intent intent = new Intent();
        intent.putStringArrayListExtra("sns_album_select_mediaobj_id_list", l7());
        setResult(0, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void o3(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (this.f157061p != null) {
            if (!x8.K0(str) && i16 != 3) {
                this.f157061p.d0(str);
            }
            if (z16) {
                this.f157061p.Y(true);
            } else {
                this.f157061p.U();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    public final void o7(boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("updateSelectButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("getCheckBoxSelectedResource", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsMethodCalculate.markEndTimeMs("getCheckBoxSelectedResource", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            i16 = R.raw.checkbox_selected_orange;
        } else {
            SnsMethodCalculate.markStartTimeMs("getCheckBoxSelectedResource", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            SnsMethodCalculate.markEndTimeMs("getCheckBoxSelectedResource", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            i16 = R.raw.radio_off;
        }
        SnsMethodCalculate.markStartTimeMs("getMSelectButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        ImageButton imageButton = (ImageButton) ((n) this.T).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSelectButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (imageButton != null) {
            imageButton.setImageResource(i16);
        }
        SnsMethodCalculate.markEndTimeMs("updateSelectButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        super.onCreate(bundle);
        oj.r0(this);
        hideTitleView();
        getWindow().addFlags(128);
        SnsMethodCalculate.markStartTimeMs("handlerIntentData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        this.f160197l1 = getIntent().getIntExtra("sns_video_scene", 0);
        String stringExtra = getIntent().getStringExtra("sns_gallery_userName");
        if (stringExtra == null) {
            stringExtra = w1.s();
            o.f(stringExtra, "getUsernameFromUserInfo(...)");
        }
        this.f160205y0 = stringExtra;
        getIntent().getIntExtra("sns_gallery_localId", 0);
        getIntent().getBooleanExtra("sns_gallery_is_self", false);
        this.f160204x0 = getIntent().getIntExtra("sns_gallery_position", 0);
        this.f160202s1 = getIntent().getIntExtra("sns_album_select_limit_count", 9);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("sns_album_select_mediaobj_id_list");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        l7().addAll(stringArrayListExtra);
        this.f160203t1 = getIntent().getIntExtra("album_show_source_type", 10);
        SnsMethodCalculate.markEndTimeMs("handlerIntentData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        enableOptionMenu(true);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        m2.j(this.S, "onDestroy: ", null);
        getWindow().clearFlags(128);
        l4.Na().O(this);
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        o.g(event, "event");
        if (i16 == 4 && event.getRepeatCount() == 0) {
            n7();
            SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            return true;
        }
        boolean zOnKeyDown = super.onKeyDown(i16, event);
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        return zOnKeyDown;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        super.onResume();
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            q84 cntMedia = snsInfoFlip.getCntMedia();
            this.f157061p.Y(cntMedia != null && cntMedia.f408100e == 6);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        super.onStart();
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("initFlipView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsInfoFlip snsInfoFlip = new SnsInfoFlip(this);
        snsInfoFlip.setVideoScene(this.f160197l1);
        snsInfoFlip.setNeedOCRImg(false);
        snsInfoFlip.setNeedScanImage(false);
        snsInfoFlip.setNeedTranslationImg(false);
        snsInfoFlip.setShowTitle(false);
        snsInfoFlip.setEnableHorLongBmpMode(false);
        snsInfoFlip.setUIFromScene(getIntent().getIntExtra("key_from_scene", 0));
        snsInfoFlip.setFromScene(w6.a());
        snsInfoFlip.f156553q = this.f160205y0;
        this.f157061p = snsInfoFlip;
        d6 d6VarJc = l4.Jc();
        String str = this.f160205y0;
        d6VarJc.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsGalleryItems", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        ArrayList arrayList = (ArrayList) ((HashMap) d6VarJc.f154373p).get(str);
        SnsMethodCalculate.markEndTimeMs("getSnsGalleryItems", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = arrayList;
        if (this.f157053e) {
            this.f157061p.V(arrayList2, this.f160205y0, this.f160204x0, T6(), this);
        } else {
            this.f157061p.V(arrayList2, this.f160205y0, this.f160204x0, S6(), this);
        }
        this.f157061p.setOnPageSelectListener(this);
        addView(this.f157061p);
        n0 n0Var = new n0(this);
        SnsMethodCalculate.markStartTimeMs("updateGalleryClickListener", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsInfoFlip snsInfoFlip2 = this.f157061p;
        if (snsInfoFlip2 == null) {
            SnsMethodCalculate.markEndTimeMs("updateGalleryClickListener", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        } else {
            snsInfoFlip2.getGallery().setSingleClickOverListener(n0Var);
            SnsMethodCalculate.markEndTimeMs("updateGalleryClickListener", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        }
        o0 o0Var = new o0(this);
        SnsMethodCalculate.markStartTimeMs("setGalleryPageChangeListener", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.G = o0Var;
        SnsMethodCalculate.markEndTimeMs("setGalleryPageChangeListener", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("initFlipView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("initSelectArea", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("getMSelectTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        TextView textView = (TextView) ((n) this.U).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSelectTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (textView != null) {
            textView.setOnClickListener(new q0(this));
        }
        SnsMethodCalculate.markStartTimeMs("getMSelectButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        ImageButton imageButton = (ImageButton) ((n) this.T).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSelectButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (imageButton != null) {
            imageButton.setOnClickListener(new r0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initSelectArea", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        setActionbarColor(getResources().getColor(R.color.rn));
        SnsMethodCalculate.markStartTimeMs("initNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        Button buttonK7 = k7();
        if (buttonK7 != null) {
            buttonK7.setText(m7(l7().size()));
            buttonK7.setContentDescription(k7().getText());
            buttonK7.setOnClickListener(new p0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("initBackButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markStartTimeMs("getMBackBtn", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        LinearLayout linearLayout = (LinearLayout) ((n) this.Y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMBackBtn", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new m0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initBackButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markEndTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        super.onStop();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }

    public final void p7(String mediaObjId, boolean z16, List mediaObjIdList) {
        SnsMethodCalculate.markStartTimeMs("updateSelectData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        o.g(mediaObjId, "mediaObjId");
        o.g(mediaObjIdList, "mediaObjIdList");
        if (z16) {
            if (!mediaObjIdList.contains(mediaObjId) || mediaObjIdList.remove(mediaObjId)) {
                mediaObjIdList.add(mediaObjId);
            }
        } else if (mediaObjIdList.contains(mediaObjId)) {
            mediaObjIdList.remove(mediaObjId);
        }
        SnsMethodCalculate.markEndTimeMs("updateSelectData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
    }
}
