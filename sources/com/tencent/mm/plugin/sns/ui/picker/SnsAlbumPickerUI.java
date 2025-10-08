package com.tencent.mm.plugin.sns.ui.picker;

import ah0.v;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.statistics.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.view.SnsAlbumPickerFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import g15.a;
import gi3.e;
import j04.b;
import j04.b1;
import j04.b2;
import j04.c1;
import j04.c2;
import j04.d1;
import j04.d2;
import j04.f1;
import j04.f2;
import j04.g0;
import j04.g1;
import j04.h1;
import j04.k1;
import j04.l1;
import j04.m1;
import j04.n1;
import j04.o1;
import j04.q1;
import j04.r1;
import j04.s1;
import j04.t1;
import j04.u1;
import j04.v1;
import j04.w1;
import j04.x1;
import j04.y1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt2.f;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import p55.j;
import ph5.c0;
import rg0.j1;
import tw4.u7;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI;", "Lcom/tencent/mm/ui/gallery/BaseMediaTabActivity;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsAlbumPickerUI extends BaseMediaTabActivity {
    public static final /* synthetic */ int I = 0;
    public r3 B;

    /* renamed from: g, reason: collision with root package name */
    public boolean f160207g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f160208h;

    /* renamed from: i, reason: collision with root package name */
    public d6 f160209i;

    /* renamed from: o, reason: collision with root package name */
    public int f160212o;

    /* renamed from: t, reason: collision with root package name */
    public long f160217t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f160218u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f160219v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f160220w;

    /* renamed from: f, reason: collision with root package name */
    public int f160206f = 9;

    /* renamed from: m, reason: collision with root package name */
    public final g f160210m = h.a(u1.f275481d);

    /* renamed from: n, reason: collision with root package name */
    public String f160211n = "";

    /* renamed from: p, reason: collision with root package name */
    public int f160213p = 10;

    /* renamed from: q, reason: collision with root package name */
    public boolean f160214q = true;

    /* renamed from: r, reason: collision with root package name */
    public String f160215r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f160216s = "";

    /* renamed from: x, reason: collision with root package name */
    public final g f160221x = h.a(new s1(this));

    /* renamed from: y, reason: collision with root package name */
    public final g f160222y = h.a(new t1(this));

    /* renamed from: z, reason: collision with root package name */
    public final g f160223z = h.a(new w1(this));
    public final g A = h.a(new d1(this));
    public final g C = h.a(new v1(this));
    public final g D = h.a(new c2(this));
    public final Runnable E = new d2(this);
    public final b F = new b1(this);
    public final b2 G = new b2(this);
    public final g H = h.a(new f1(this));

    public static final void O6(SnsAlbumPickerUI snsAlbumPickerUI) {
        SnsMethodCalculate.markStartTimeMs("access$fetchNextPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("fetchNextPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("showLoadingMoreFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.setBounceEnabled(false);
        if (snsAlbumPickerUI.f160208h || !snsAlbumPickerUI.f160214q) {
            SnsMethodCalculate.markEndTimeMs("showLoadingMoreFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        } else {
            snsAlbumPickerUI.T6().post(new x1(snsAlbumPickerUI));
            SnsMethodCalculate.markEndTimeMs("showLoadingMoreFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        }
        snsAlbumPickerUI.T6().postDelayed(new c1(snsAlbumPickerUI), 0L);
        SnsMethodCalculate.markEndTimeMs("fetchNextPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("access$fetchNextPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    public static final /* synthetic */ RecyclerView P6(SnsAlbumPickerUI snsAlbumPickerUI) {
        SnsMethodCalculate.markStartTimeMs("access$getMAlbumRv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        RecyclerView recyclerViewT6 = snsAlbumPickerUI.T6();
        SnsMethodCalculate.markEndTimeMs("access$getMAlbumRv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return recyclerViewT6;
    }

    public static final /* synthetic */ boolean Q6(SnsAlbumPickerUI snsAlbumPickerUI) {
        SnsMethodCalculate.markStartTimeMs("access$getMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean z16 = snsAlbumPickerUI.f160214q;
        SnsMethodCalculate.markEndTimeMs("access$getMHasMore$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return z16;
    }

    public static final /* synthetic */ g0 R6(SnsAlbumPickerUI snsAlbumPickerUI) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAlbumPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        g0 g0VarW6 = snsAlbumPickerUI.W6();
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAlbumPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return g0VarW6;
    }

    public static final boolean S6(SnsAlbumPickerUI snsAlbumPickerUI) {
        SnsMethodCalculate.markStartTimeMs("access$isNeedAutoLoopDataFetch", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("isNeedAutoLoopDataFetch", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean z16 = snsAlbumPickerUI.f160212o <= 2 || snsAlbumPickerUI.W6().getItemCount() <= 24;
        SnsMethodCalculate.markEndTimeMs("isNeedAutoLoopDataFetch", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("access$isNeedAutoLoopDataFetch", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return z16;
    }

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public View L6() {
        SnsMethodCalculate.markStartTimeMs("getFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("getFooterView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerFooter snsAlbumPickerFooter = (SnsAlbumPickerFooter) ((n) this.H).getValue();
        SnsMethodCalculate.markEndTimeMs("getFooterView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("getFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return snsAlbumPickerFooter;
    }

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public void M6(AppCompatActivity activity) {
        SnsMethodCalculate.markStartTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        o.g(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            activity.getWindow().setDecorFitsSystemWindows(false);
        }
        Window window = activity.getWindow();
        if (window != null) {
            window.clearFlags(1024);
        }
        SnsMethodCalculate.markEndTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    public final RecyclerView T6() {
        SnsMethodCalculate.markStartTimeMs("getMAlbumRv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Object value = ((n) this.f160221x).getValue();
        o.f(value, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) value;
        SnsMethodCalculate.markEndTimeMs("getMAlbumRv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return recyclerView;
    }

    public final Button U6() {
        SnsMethodCalculate.markStartTimeMs("getMNextBtn", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Object value = ((n) this.f160222y).getValue();
        o.f(value, "getValue(...)");
        Button button = (Button) value;
        SnsMethodCalculate.markEndTimeMs("getMNextBtn", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return button;
    }

    public final String V6() {
        SnsMethodCalculate.markStartTimeMs("getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Object value = ((n) this.f160210m).getValue();
        o.f(value, "getValue(...)");
        String str = (String) value;
        SnsMethodCalculate.markEndTimeMs("getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return str;
    }

    public final g0 W6() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAlbumPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        g0 g0Var = (g0) ((n) this.C).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsAlbumPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return g0Var;
    }

    public final TextView X6() {
        SnsMethodCalculate.markStartTimeMs("getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        TextView textView = (TextView) ((n) this.f160223z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateDataTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return textView;
    }

    public final String Y6(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (getIntent().getIntExtra("query_source_type", 0) == 43) {
            if (i16 <= 0) {
                String string = getContext().getResources().getString(R.string.f46412v5);
                o.f(string, "getString(...)");
                SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
                return string;
            }
            String str = getContext().getResources().getString(R.string.f46412v5) + '(' + i16 + ')';
            SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            return str;
        }
        if (i16 <= 0) {
            String string2 = getContext().getResources().getString(R.string.f46473ww);
            o.f(string2, "getString(...)");
            SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            return string2;
        }
        String str2 = getContext().getResources().getString(R.string.f46473ww) + '(' + i16 + ')';
        SnsMethodCalculate.markEndTimeMs("getNextButtonText", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return str2;
    }

    public final j04.g Z6() {
        SnsMethodCalculate.markStartTimeMs("getSnsFileSaveHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        j04.g gVar = (j04.g) ((n) this.D).getValue();
        SnsMethodCalculate.markEndTimeMs("getSnsFileSaveHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return gVar;
    }

    public final int a7() {
        SnsMethodCalculate.markStartTimeMs("getSnsServerType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        int i16 = this.f160213p;
        SnsMethodCalculate.markEndTimeMs("getSnsServerType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return i16;
    }

    public final void b7(List selectItemList) throws JSONException, Resources.NotFoundException, NumberFormatException {
        String strL;
        SnsMethodCalculate.markStartTimeMs("startDownloadMedia", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        o.g(selectItemList, "selectItemList");
        String string = getContext().getResources().getString(R.string.j97);
        SnsMethodCalculate.markStartTimeMs("showMaterialLoadingDialog", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        this.B = r3.g(getContext(), string, true, 3, new y1(this));
        SnsMethodCalculate.markEndTimeMs("showMaterialLoadingDialog", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        j04.g gVarZ6 = Z6();
        gVarZ6.getClass();
        SnsMethodCalculate.markStartTimeMs("downLoadSnsMediaFileList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        gVarZ6.e().clear();
        gVarZ6.e().addAll(selectItemList);
        gVarZ6.d().clear();
        gVarZ6.f275407e = new LinkedHashMap(gVarZ6.e().size());
        gVarZ6.f275404b = true;
        SnsMethodCalculate.markStartTimeMs("getDownLoadManager", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        m0 m0VarZb = l4.Zb();
        m0VarZb.c(gVarZ6.f275411i);
        SnsMethodCalculate.markEndTimeMs("getDownLoadManager", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        gVarZ6.f275408f = m0VarZb;
        Iterator it = selectItemList.iterator();
        while (it.hasNext()) {
            f2 f2Var = (f2) it.next();
            if (f2Var.b().f408100e == 6) {
                strL = f6.b(f2Var.a().getLocalid(), f2Var.b());
                if (strL == null) {
                    strL = "";
                }
            } else {
                strL = i1.l(f2Var.b());
            }
            if (x8.K0(strL)) {
                m2.e("MicroMsg.SnsAlbumPickerDownloadHelper", "downLoadSnsMediaFileList: destFilePath null, mediaObj id:" + f2Var.b().f408099d, null);
            }
            Map map = gVarZ6.f275407e;
            if (map != null) {
                String Id = f2Var.b().f408099d;
                o.f(Id, "Id");
                o.d(strL);
            }
        }
        j04.g.c(gVarZ6, null, 1, null);
        SnsMethodCalculate.markEndTimeMs("downLoadSnsMediaFileList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("startDownloadMedia", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    public final void c7(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateNextButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Button buttonU6 = U6();
        SnsMethodCalculate.markStartTimeMs("isNextButtonEnable", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean z16 = 1 <= i16 && i16 <= this.f160206f;
        SnsMethodCalculate.markEndTimeMs("isNextButtonEnable", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        buttonU6.setEnabled(z16);
        U6().setText(Y6(i16));
        if (i16 > 0) {
            SnsMethodCalculate.markStartTimeMs("getFooterView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsAlbumPickerFooter snsAlbumPickerFooter = (SnsAlbumPickerFooter) ((n) this.H).getValue();
            SnsMethodCalculate.markEndTimeMs("getFooterView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            Button button = (Button) snsAlbumPickerFooter.findViewById(R.id.kap);
            button.setEnabled(true);
            button.setText(Y6(i16));
            a aVar = this.f195530e;
            if (aVar != null) {
                ((f) aVar).M3();
            }
        } else {
            a aVar2 = this.f195530e;
            if (aVar2 != null) {
                ((f) aVar2).K3();
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateNextButtonState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        super.finish();
        Integer numValueOf = Integer.valueOf(getIntent().getIntExtra("KEY_PARAMS_EXIT_ANIM", -1));
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            overridePendingTransition(-1, numValueOf.intValue());
        }
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        SnsMethodCalculate.markStartTimeMs("getCustomBounceId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("getCustomBounceId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return R.id.jdy;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        return R.layout.c9w;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException, NumberFormatException {
        String str;
        int i18;
        byte[] byteArray;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        super.onActivityResult(i16, i17, intent);
        if (i16 == 8) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("sns_album_select_mediaobj_id_list") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            g0 g0VarW6 = W6();
            g0VarW6.getClass();
            SnsMethodCalculate.markStartTimeMs("getSelectedItemListByMediaId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            ArrayList arrayList = new ArrayList();
            if (stringArrayListExtra.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("getSelectedItemListByMediaId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            } else {
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    SnsMethodCalculate.markStartTimeMs("getMObjIdMediaInfoMap", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                    Map map = (Map) ((n) g0VarW6.f275418n).getValue();
                    SnsMethodCalculate.markEndTimeMs("getMObjIdMediaInfoMap", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                    f2 f2Var = (f2) map.get(next);
                    if (f2Var != null) {
                        arrayList.add(f2Var);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getSelectedItemListByMediaId", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            }
            g0 g0VarW62 = W6();
            g0VarW62.getClass();
            SnsMethodCalculate.markStartTimeMs("updateSelectedState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it5 = g0VarW62.M().iterator();
            while (it5.hasNext()) {
                int iK = g0VarW62.K((f2) it5.next());
                if (iK != -1) {
                    linkedHashSet.add(Integer.valueOf(iK));
                }
            }
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                int iK2 = g0VarW62.K((f2) it6.next());
                if (iK2 != -1) {
                    linkedHashSet.add(Integer.valueOf(iK2));
                }
            }
            g0VarW62.M().clear();
            g0VarW62.M().addAll(arrayList);
            Iterator it7 = linkedHashSet.iterator();
            while (it7.hasNext()) {
                g0VarW62.notifyItemChanged(((Number) it7.next()).intValue());
            }
            SnsMethodCalculate.markEndTimeMs("updateSelectedState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            c7(arrayList.size());
            if (i17 == -1 && (!stringArrayListExtra.isEmpty())) {
                b7(arrayList);
            }
        } else if (i16 == 292) {
            i iVar = i.f155097a;
            i.b(iVar, 107, 0, 0L, 0, this.f160216s, 12, null);
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
            Bundle bundle = e.f247261c.f247263b;
            SnsMethodCalculate.markStartTimeMs("onMediaGeneratedEnterFinderPostUI", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            m2.j("MicroMsg.SnsAlbumPickerUI", "onMediaGeneratedEnterFinderPostUI", null);
            Intent intent2 = getIntent();
            if (captureDataManager$CaptureVideoNormalModel != null) {
                Intent intent3 = new Intent();
                if (this.f160218u) {
                    intent3.putExtras(intent2);
                }
                v.l(intent3, bundle, "ORIGIN_MUSIC_PATH");
                v.l(intent3, bundle, "ORIGIN_BGM_URL");
                v.e(intent3, bundle, "MEDIA_IS_MUTE", false, 4, null);
                v.e(intent3, bundle, "MUSIC_IS_MUTE", false, 4, null);
                v.h(intent3, bundle, "SOUND_TRACK_TYPE", 0, 4, null);
                v.l(intent3, bundle, "MUSIC_FEED_ID");
                if (bundle != null) {
                    byte[] byteArray2 = bundle.getByteArray("MEDIA_EXTRA_MUSIC");
                    if (byteArray2 != null) {
                        intent3.putExtra("MEDIA_EXTRA_MUSIC", byteArray2);
                    }
                    byte[] byteArray3 = bundle.getByteArray("ORIGIN_MUSIC_INFO");
                    if (byteArray3 != null) {
                        intent3.putExtra("ORIGIN_MUSIC_INFO", byteArray3);
                    }
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("KEY_POST_HALF_RECT_LIST");
                    if (parcelableArrayList != null) {
                        intent3.putExtra("KEY_POST_HALF_RECT_LIST", parcelableArrayList);
                    }
                }
                ArrayList arrayList2 = (ArrayList) captureDataManager$CaptureVideoNormalModel.a().b("KEY_IMAGE_QUALITY_INT_ARRAY", new ArrayList());
                List list = captureDataManager$CaptureVideoNormalModel.f146452m;
                if (list != null && true == (list.isEmpty() ^ true)) {
                    intent3.putExtra("postType", 2);
                    o.f(list, "getMultiImagePath(...)");
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it8 = list.iterator();
                    while (it8.hasNext()) {
                        arrayList3.add((String) it8.next());
                    }
                    intent3.putExtra("postMediaList", arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    for (Iterator it9 = list.iterator(); it9.hasNext(); it9 = it9) {
                        arrayList4.add(2);
                    }
                    intent3.putExtra("postTypeList", arrayList4);
                    intent3.putExtra("postThumbList", c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
                    if (arrayList2 != null && arrayList2.size() == list.size()) {
                        intent3.putExtra("key_post_media_quality_list", arrayList2);
                    }
                    v.j(intent3, bundle, "KEY_POST_HALF_IMAGE_LIST");
                    i18 = 0;
                } else {
                    intent3.putExtra("postType", 4);
                    intent3.putExtra("postMediaList", c0.d(captureDataManager$CaptureVideoNormalModel.f146447e));
                    i18 = 0;
                    intent3.putExtra("postTypeList", c0.d(4));
                    intent3.putExtra("postThumbList", c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
                    if (arrayList2 != null && arrayList2.size() == 1) {
                        intent3.putExtra("key_post_media_quality_list", arrayList2);
                    }
                    if (bundle != null && (byteArray = bundle.getByteArray("video_composition")) != null) {
                        intent3.putExtra("video_composition", byteArray);
                    }
                }
                intent3.putExtra("post_id", this.f160215r);
                intent3.putExtra("edit_id", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MULTI_MEDIA_EDIT_ID_STRING", ""));
                intent3.putExtra("key_finder_post_from", intent2.getIntExtra("key_finder_post_from", -1));
                intent3.addFlags(67108864);
                intent3.setClassName(this, "com.tencent.mm.plugin.finder.ui.FinderPostUI");
                iVar.a(107, 1, System.currentTimeMillis() - this.f160217t, 1, this.f160216s);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(intent3);
                Collections.reverse(arrayList5);
                str = "onMediaGeneratedEnterFinderPostUI";
                ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI", "onMediaGeneratedEnterFinderPostUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/recordvideo/jumper/CaptureDataManager$CaptureVideoNormalModel;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList5.get(i18));
                ie0.a.f(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI", "onMediaGeneratedEnterFinderPostUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/recordvideo/jumper/CaptureDataManager$CaptureVideoNormalModel;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                finish();
            } else {
                str = "onMediaGeneratedEnterFinderPostUI";
            }
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        i.f155097a.a(107, 1, System.currentTimeMillis() - this.f160217t, 0, this.f160216s);
        super.onBackPressed();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        m2.j("MicroMsg.SnsAlbumPickerUI", "onCreate", null);
        super.onCreate(bundle);
        j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBgColor(getResources().getColor(R.color.f35993rn));
        }
        SnsMethodCalculate.markStartTimeMs("handleIntent", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        String stringExtra = getIntent().getStringExtra("key_finder_post_id");
        if (stringExtra == null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j1.b().j());
            sb6.append('_');
            boolean z16 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            stringExtra = sb6.toString();
        }
        this.f160215r = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_finder_context_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f160216s = stringExtra2;
        this.f160218u = getIntent().getBooleanExtra("album_from_finder_add_media", false);
        String stringExtra3 = getIntent().getStringExtra("sns_userName");
        if (stringExtra3 == null) {
            stringExtra3 = V6();
        }
        this.f160211n = stringExtra3;
        this.f160213p = getIntent().getIntExtra("album_show_source_type", 10);
        this.f160220w = getIntent().getBooleanExtra("album_select_only", false);
        this.f160206f = getIntent().getIntExtra("album_select_count_limit", 9);
        SnsMethodCalculate.markEndTimeMs("handleIntent", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean booleanExtra = getIntent().getBooleanExtra("album_show_actionbar", true);
        boolean booleanExtra2 = getIntent().getBooleanExtra("album_show_footerbar", true);
        if (booleanExtra) {
            setMMTitle(getContext().getResources().getString(R.string.j9a));
            setBackBtn(new g1(this), R.drawable.f37534b6);
            setActionbarColor(getResources().getColor(R.color.f35993rn));
        } else {
            hideActionbarLine();
            hideActionBarOperationArea();
            _hideActionBar();
        }
        SnsMethodCalculate.markStartTimeMs("getFooterBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        View view = (View) ((n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getFooterBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        int i16 = !booleanExtra2 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI", "initActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI", "initActionBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initSnsAlbumNavigationBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        setNavigationbarColor(getResources().getColor(R.color.f35993rn));
        SnsMethodCalculate.markEndTimeMs("initSnsAlbumNavigationBar", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initSnsAlbumRecyclerView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        d6 d6VarJc = this.f160209i;
        if (d6VarJc == null) {
            d6VarJc = l4.Jc();
        }
        this.f160209i = d6VarJc;
        RecyclerView recyclerViewT6 = T6();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.B = new o1(this);
        recyclerViewT6.setLayoutManager(gridLayoutManager);
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        Resources resources = context.getResources();
        o.f(resources, "getResources(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        SnsMethodCalculate.markStartTimeMs("setHorizontalSpan", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f37413aa5);
        SnsMethodCalculate.markEndTimeMs("setHorizontalSpan", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markStartTimeMs("setVerticalSpan", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f37413aa5);
        SnsMethodCalculate.markEndTimeMs("setVerticalSpan", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markStartTimeMs("setShowLastLine", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markEndTimeMs("setShowLastLine", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markStartTimeMs("addIgnoreItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        linkedHashSet.add(2);
        SnsMethodCalculate.markEndTimeMs("addIgnoreItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markStartTimeMs("addIgnoreItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        linkedHashSet.add(4);
        SnsMethodCalculate.markEndTimeMs("addIgnoreItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        j04.h hVar = new j04.h(dimensionPixelSize, dimensionPixelSize2, -16777216, false, linkedHashSet);
        SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration$Builder");
        T6().N(hVar);
        T6().f(new q1(this));
        T6().postDelayed(new r1(this), 0L);
        SnsMethodCalculate.markEndTimeMs("initSnsAlbumRecyclerView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        W6().F(this.f160211n);
        g0 g0VarW6 = W6();
        h1 h1Var = new h1(this);
        g0VarW6.getClass();
        SnsMethodCalculate.markStartTimeMs("setMOnPreload", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW6.f275423s = h1Var;
        SnsMethodCalculate.markEndTimeMs("setMOnPreload", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0VarW62 = W6();
        j04.i1 i1Var = new j04.i1(this);
        g0VarW62.getClass();
        SnsMethodCalculate.markStartTimeMs("setMLoadDataFinishCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW62.f275420p = i1Var;
        SnsMethodCalculate.markEndTimeMs("setMLoadDataFinishCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0VarW63 = W6();
        j04.j1 j1Var = new j04.j1(this);
        g0VarW63.getClass();
        SnsMethodCalculate.markStartTimeMs("setMOnSelectItemChangedCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW63.f275421q = j1Var;
        SnsMethodCalculate.markEndTimeMs("setMOnSelectItemChangedCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0VarW64 = W6();
        k1 k1Var = new k1(this);
        g0VarW64.getClass();
        SnsMethodCalculate.markStartTimeMs("setMOnGridMediaClickListener", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW64.f275422r = k1Var;
        SnsMethodCalculate.markEndTimeMs("setMOnGridMediaClickListener", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0VarW65 = W6();
        l1 l1Var = new l1(this);
        g0VarW65.getClass();
        SnsMethodCalculate.markStartTimeMs("setMOnShowLoadingFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW65.f275424t = l1Var;
        SnsMethodCalculate.markEndTimeMs("setMOnShowLoadingFooter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0 g0VarW66 = W6();
        m1 m1Var = new m1(this);
        g0VarW66.getClass();
        SnsMethodCalculate.markStartTimeMs("setMOnSelectReachLimitCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0VarW66.f275425u = m1Var;
        SnsMethodCalculate.markEndTimeMs("setMOnSelectReachLimitCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        T6().setAdapter(W6());
        SnsMethodCalculate.markEndTimeMs("initPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("initSnsAlbumNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        Button buttonU6 = U6();
        g0 g0VarW67 = W6();
        g0VarW67.getClass();
        SnsMethodCalculate.markStartTimeMs("getSelectedCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        int size = g0VarW67.M().size();
        SnsMethodCalculate.markEndTimeMs("getSelectedCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markStartTimeMs("isNextButtonEnable", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean z17 = 1 <= size && size <= this.f160206f;
        SnsMethodCalculate.markEndTimeMs("isNextButtonEnable", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        buttonU6.setEnabled(z17);
        U6().setOnClickListener(new n1(this));
        SnsMethodCalculate.markEndTimeMs("initSnsAlbumNextButton", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("checkNetworkState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (!w4.s(getContext())) {
            u7.makeText(getContext(), R.string.f46471wu, 0).show();
        }
        SnsMethodCalculate.markEndTimeMs("checkNetworkState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        i.b(i.f155097a, 107, 0, 0L, 0, this.f160216s, 12, null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d6 d6Var;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        m2.j("MicroMsg.SnsAlbumPickerUI", "onDestroy", null);
        super.onDestroy();
        this.f160207g = true;
        l4.Jc().b(this.f160211n);
        l4.sd().removeCallbacks(this.E);
        if (j1.b().m() && (d6Var = this.f160209i) != null) {
            d6Var.c(this.G, a7());
        }
        Z6().f();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        super.onPause();
        m2.j("MicroMsg.SnsAlbumPickerUI", "onPause", null);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        m2.j("MicroMsg.SnsAlbumPickerUI", "onResume", null);
        super.onResume();
        this.f160217t = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
    }
}
