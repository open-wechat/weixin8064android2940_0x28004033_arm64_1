package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes7.dex */
public final class h1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public r3 f96389d;

    /* renamed from: e, reason: collision with root package name */
    public View f96390e;

    /* renamed from: f, reason: collision with root package name */
    public View f96391f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f96392g;

    /* renamed from: h, reason: collision with root package name */
    public View f96393h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f96394i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f96395m;

    /* renamed from: n, reason: collision with root package name */
    public View f96396n;

    /* renamed from: o, reason: collision with root package name */
    public WeImageView f96397o;

    /* renamed from: p, reason: collision with root package name */
    public String f96398p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f96399q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f96400r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96398p = "";
    }

    public static final void B3(h1 h1Var) {
        h1Var.getClass();
        if (!rg0.j1.u().l()) {
            u7.l(h1Var.getActivity());
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("album_min_ratio_limit", 0.33333334f);
        intent.putExtra("album_max_ratio_limit", 3.0f);
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        AppCompatActivity activity = h1Var.getActivity();
        ((i70.e) oVar).getClass();
        g7.g(activity, 20000, intent);
    }

    public final void C3() throws Resources.NotFoundException {
        this.f96400r = true;
        int color = getResources().getColor(R.color.f35812mj);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(true);
        ImageView imageView = this.f96394i;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
        imageView.setVisibility(0);
        ImageView imageView2 = this.f96395m;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("coverMaskImageView");
            throw null;
        }
        imageView2.setVisibility(0);
        View view = this.f96396n;
        if (view == null) {
            kotlin.jvm.internal.o.o("coverMaskContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC", "onCoverSet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC", "onCoverSet", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f96392g;
        if (textView != null) {
            textView.setText(getResources().getString(R.string.cii));
        }
        TextView textView2 = this.f96392g;
        if (textView2 != null) {
            textView2.setTextColor(color);
        }
        WeImageView weImageView = this.f96397o;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("addCoverIcon");
            throw null;
        }
        weImageView.setIconColor(color);
        WeImageView weImageView2 = this.f96397o;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("addCoverIcon");
            throw null;
        }
        weImageView2.setImageResource(R.raw.icons_filled_delete);
        View view2 = this.f96391f;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.f38310v9);
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        c1 c1Var = (c1) d05.z.f207384a.a(activity2).a(c1.class);
        int color2 = c1Var.getResources().getColor(R.color.f35814ml);
        TextView textView3 = c1Var.f96356g;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("nickNameText");
            throw null;
        }
        textView3.setTextColor(c1Var.getResources().getColor(R.color.BW_100_Alpha_0_8));
        c1Var.G3(color2);
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText.setBackgroundResource(R.drawable.aau);
        MMEditText mMEditText2 = c1Var.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText2.setBackgroundResource(R.drawable.aau);
        TextView textView4 = c1Var.f96360n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
        textView4.setBackgroundResource(R.drawable.aau);
        MMEditText mMEditText3 = c1Var.f96354e;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText3.setHintTextColor(c1Var.getResources().getColor(R.color.f35817mo));
        MMEditText mMEditText4 = c1Var.f96355f;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText4.setHintTextColor(c1Var.getResources().getColor(R.color.f35817mo));
        TextView textView5 = c1Var.f96360n;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
        textView5.setHintTextColor(c1Var.getResources().getColor(R.color.f35817mo));
        c1Var.F3(true);
    }

    public final void D3() throws Resources.NotFoundException {
        this.f96400r = false;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(oj.C());
        ImageView imageView = this.f96394i;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = this.f96395m;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("coverMaskImageView");
            throw null;
        }
        imageView2.setVisibility(8);
        View view = this.f96396n;
        if (view == null) {
            kotlin.jvm.internal.o.o("coverMaskContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC", "onCoverUnset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC", "onCoverUnset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int color = getResources().getColor(R.color.FG_0);
        TextView textView = this.f96392g;
        if (textView != null) {
            textView.setTextColor(color);
        }
        WeImageView weImageView = this.f96397o;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("addCoverIcon");
            throw null;
        }
        weImageView.setIconColor(color);
        WeImageView weImageView2 = this.f96397o;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("addCoverIcon");
            throw null;
        }
        weImageView2.setImageResource(R.raw.icon_filled_add);
        View view2 = this.f96391f;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.f38309v8);
        }
        TextView textView2 = this.f96392g;
        if (textView2 != null) {
            textView2.setText(getResources().getString(R.string.ci9));
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        c1 c1Var = (c1) d05.z.f207384a.a(activity2).a(c1.class);
        c1Var.G3(c1Var.getResources().getColor(R.color.f35552f5));
        TextView textView3 = c1Var.f96356g;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("nickNameText");
            throw null;
        }
        textView3.setTextColor(c1Var.getResources().getColor(R.color.FG_0));
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText.setBackgroundResource(R.drawable.aat);
        MMEditText mMEditText2 = c1Var.f96354e;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText2.setHintTextColor(c1Var.getResources().getColor(R.color.BW_0_Alpha_0_3));
        MMEditText mMEditText3 = c1Var.f96355f;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText3.setBackgroundResource(R.drawable.aat);
        MMEditText mMEditText4 = c1Var.f96355f;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText4.setHintTextColor(c1Var.getResources().getColor(R.color.BW_0_Alpha_0_3));
        TextView textView4 = c1Var.f96360n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
        textView4.setHintTextColor(c1Var.getResources().getColor(R.color.BW_0_Alpha_0_3));
        TextView textView5 = c1Var.f96360n;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
        textView5.setBackgroundResource(R.drawable.aat);
        c1Var.F3(false);
    }

    public final void E3(String str) throws Resources.NotFoundException {
        if (x8.K0(str) || !w6.k(str)) {
            u7.makeText(getActivity(), R.string.cih, 0).show();
            m2.e(d05.o.TAG, "ERROR! filePath=" + str, null);
            return;
        }
        r3 r3Var = this.f96389d;
        if (r3Var != null && !r3Var.isShowing()) {
            r3Var.show();
        }
        this.f96399q = true;
        this.f96398p = str == null ? "" : str;
        F3(str);
        C3();
    }

    public final void F3(String str) {
        oe2.s0 s0Var = new oe2.s0(str == null ? "" : str);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarA = p1Var.e().a(s0Var);
        cVarA.h(p1Var.h(oe2.o1.f319039u));
        cVarA.f247285d = new g1(str, this);
        ImageView imageView = this.f96394i;
        if (imageView != null) {
            cVarA.c(imageView);
        } else {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i17 != -1) {
            return;
        }
        switch (i16) {
            case 20000:
                Uri data = intent.getData();
                String inputPath = data != null ? data.getPath() : null;
                if (inputPath == null || inputPath.length() == 0) {
                    m2.s(d05.o.TAG, "filePath is null.try to getResultPhotoPath.", null);
                    j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                    AppCompatActivity activity = getActivity();
                    j9 j9Var = j9.f96800a;
                    String str = j9.f96809j;
                    ((i70.e) oVar).getClass();
                    inputPath = g7.b(activity, intent, str);
                }
                m2.j(d05.o.TAG, "filePath[" + inputPath + "] " + intent, null);
                if (!(inputPath == null || inputPath.length() == 0)) {
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    AppCompatActivity context = getActivity();
                    j0Var.getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(inputPath, "inputPath");
                    RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(inputPath, "");
                    recordConfigProviderB.F = 11;
                    Bundle bundle = new Bundle();
                    bundle.putFloat("crop_fix_ratio", 0.75f);
                    recordConfigProviderB.M = bundle;
                    ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                    recordConfigProviderB.a(1, "com.tencent.mm.plugin.finder.edit.FinderFixRatioPhoneEditPluginLayout");
                    gi3.e.f247261c.f247262a = null;
                    gi3.i.f247264a.f(context, 20002, R.anim.f34573p, R.anim.f34573p, recordConfigProviderB, 1, 1);
                    break;
                } else {
                    m2.e(d05.o.TAG, "filePath is null.", null);
                    break;
                }
                break;
            case 20001:
                E3(intent.getStringExtra("key_result_img_path"));
                break;
            case 20002:
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                StringBuilder sb6 = new StringBuilder("REQUEST_CODE_CROP_FIX_IMAGE model: ");
                sb6.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
                m2.j(d05.o.TAG, sb6.toString(), null);
                if (captureDataManager$CaptureVideoNormalModel != null) {
                    Boolean bool = captureDataManager$CaptureVideoNormalModel.f146450h;
                    kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
                    if (bool.booleanValue() && !x8.K0(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                        E3(captureDataManager$CaptureVideoNormalModel.f146448f);
                        break;
                    } else {
                        u7.makeText(getActivity(), R.string.cih, 0).show();
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws Resources.NotFoundException {
        super.onCreateAfter(bundle);
        View viewFindViewById = getActivity().findViewById(R.id.f39311i3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f96394i = (ImageView) viewFindViewById;
        View viewFindViewById2 = getActivity().findViewById(R.id.f40994e92);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f96397o = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.f39314i6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f96395m = (ImageView) viewFindViewById3;
        View viewFindViewById4 = getActivity().findViewById(R.id.f39313i5);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f96396n = viewFindViewById4;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type android.app.Activity");
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f16 = displayMetrics.widthPixels / 0.75f;
        ImageView imageView = this.f96395m;
        View view = null;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverMaskImageView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = (int) f16;
        ImageView imageView2 = this.f96395m;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("coverMaskImageView");
            throw null;
        }
        imageView2.setLayoutParams(layoutParams);
        this.f96391f = getActivity().findViewById(R.id.f40993e91);
        this.f96392g = (TextView) getActivity().findViewById(R.id.f40995e93);
        this.f96389d = r3.d(getActivity(), getString(R.string.f46576zq), false, 0, null);
        this.f96390e = getActivity().findViewById(R.id.f40990e84);
        View viewFindViewById5 = getActivity().findViewById(R.id.e88);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new d1(this));
            view = viewFindViewById5;
        }
        this.f96393h = view;
        String stringExtra = getIntent().getStringExtra("key_activity_local_cover_url");
        if (x8.K0(stringExtra)) {
            D3();
        } else {
            F3(stringExtra);
            C3();
        }
        View view2 = this.f96391f;
        if (view2 != null) {
            view2.setOnClickListener(new e1(this));
        }
    }
}
