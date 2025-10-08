package com.tencent.mm.plugin.appbrand.keylogger;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.keylogger.base.IKeyStepAnalyser$StepLogInfo;
import com.tencent.mm.plugin.appbrand.keylogger.stepview.VerticalStepView;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class KeyStepAnalyserDetailActivity extends KeyStepBaseActivity {

    /* renamed from: x, reason: collision with root package name */
    public static final SimpleDateFormat f79236x = new SimpleDateFormat("HH:mm:ss");

    /* renamed from: e, reason: collision with root package name */
    public View f79237e;

    /* renamed from: f, reason: collision with root package name */
    public View f79238f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f79239g;

    /* renamed from: h, reason: collision with root package name */
    public ScaleGestureDetector f79240h;

    /* renamed from: i, reason: collision with root package name */
    public float f79241i;

    /* renamed from: m, reason: collision with root package name */
    public float f79242m;

    /* renamed from: n, reason: collision with root package name */
    public float f79243n;

    /* renamed from: o, reason: collision with root package name */
    public float f79244o;

    /* renamed from: r, reason: collision with root package name */
    public Class f79247r;

    /* renamed from: s, reason: collision with root package name */
    public String f79248s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f79249t;

    /* renamed from: u, reason: collision with root package name */
    public Map f79250u;

    /* renamed from: v, reason: collision with root package name */
    public Map f79251v;

    /* renamed from: p, reason: collision with root package name */
    public float f79245p = 1.0f;

    /* renamed from: q, reason: collision with root package name */
    public float f79246q = 1.0f;

    /* renamed from: w, reason: collision with root package name */
    public final ScaleGestureDetector.OnScaleGestureListener f79252w = new p(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f79240h == null || this.f79237e.getVisibility() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        super.dispatchTouchEvent(motionEvent);
        return this.f79240h.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.KeyStepBaseActivity
    public int getLayoutId() {
        return R.layout.f44034c1;
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.KeyStepBaseActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        long j16;
        char c16;
        int i16;
        int i17;
        char c17;
        long j17;
        int length;
        SpannableString spannableString;
        super.onCreate(bundle);
        this.f79237e = findViewById(R.id.cyb);
        this.f79238f = findViewById(R.id.f43483o82);
        this.f79247r = (Class) getIntent().getSerializableExtra("key_process_class");
        this.f79248s = getIntent().getStringExtra("key_process_category");
        this.f79253d.setText(getString(R.string.f48193g71));
        TextView textView = (TextView) findViewById(R.id.hq8);
        View viewFindViewById = findViewById(R.id.cyc);
        textView.setText(getIntent().getStringExtra("key_info"));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36672h9);
        TextView textView2 = (TextView) findViewById(R.id.h6_);
        String str = getString(R.string.g77) + " ";
        String str2 = getString(R.string.f48197g75) + " ";
        String str3 = getString(R.string.g76) + " ";
        SpannableString spannableString2 = new SpannableString(str + str2 + str3 + getString(R.string.g78));
        Object obj = u3.j.f369215a;
        Drawable drawableB = u3.e.b(this, R.drawable.bru);
        drawableB.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        ImageSpan imageSpan = new ImageSpan(drawableB, 0);
        int i18 = 1;
        spannableString2.setSpan(imageSpan, 0, 1, 17);
        int length2 = str.length() + 0;
        Drawable drawableB2 = u3.e.b(this, R.drawable.brt);
        drawableB2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        spannableString2.setSpan(new ImageSpan(drawableB2, 0), length2, length2 + 1, 17);
        int length3 = length2 + str2.length();
        Drawable drawableB3 = u3.e.b(this, R.drawable.brs);
        drawableB3.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        spannableString2.setSpan(new ImageSpan(drawableB3, 0), length3, length3 + 1, 17);
        int length4 = length3 + str3.length();
        Drawable drawableB4 = u3.e.b(this, R.drawable.brv);
        drawableB4.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        spannableString2.setSpan(new ImageSpan(drawableB4, 0), length4, length4 + 1, 17);
        textView2.setText(spannableString2);
        viewFindViewById.setOnClickListener(new l(this));
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("steps");
        LinkedList linkedList = new LinkedList(parcelableArrayListExtra);
        Collections.sort(linkedList, new m(this));
        this.f79251v = new HashMap();
        int i19 = 0;
        while (true) {
            j16 = 0;
            c16 = 3;
            if (i19 >= linkedList.size() || i19 > 3) {
                break;
            }
            IKeyStepAnalyser$StepLogInfo iKeyStepAnalyser$StepLogInfo = (IKeyStepAnalyser$StepLogInfo) linkedList.get(i19);
            if (iKeyStepAnalyser$StepLogInfo.f79269m > 0 && !"END".equals(iKeyStepAnalyser$StepLogInfo.f79265f)) {
                ((HashMap) this.f79251v).put(((IKeyStepAnalyser$StepLogInfo) linkedList.get(i19)).f79265f, Boolean.TRUE);
            }
            i19++;
        }
        HashMap map = new HashMap();
        for (int i26 = 0; i26 < parcelableArrayListExtra.size(); i26++) {
            IKeyStepAnalyser$StepLogInfo iKeyStepAnalyser$StepLogInfo2 = (IKeyStepAnalyser$StepLogInfo) parcelableArrayListExtra.get(i26);
            map.put(iKeyStepAnalyser$StepLogInfo2.f79265f, iKeyStepAnalyser$StepLogInfo2);
        }
        List listA = b0.a(this.f79247r, this.f79248s);
        this.f79250u = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i27 = 0;
        while (i27 < listA.size()) {
            y81.h hVar = (y81.h) ((y81.o) listA.get(i27)).f432851a;
            IKeyStepAnalyser$StepLogInfo iKeyStepAnalyser$StepLogInfo3 = (IKeyStepAnalyser$StepLogInfo) map.get(hVar.f432836b);
            String str4 = hVar.f432839e;
            String str5 = hVar.f432836b;
            if (iKeyStepAnalyser$StepLogInfo3 == null) {
                i16 = hVar.f432838d ? -2 : -1;
                if (x8.K0(str4)) {
                    str4 = str5;
                }
                spannableString = new SpannableString(str4);
                j17 = j16;
                c17 = c16;
                i17 = i18;
            } else {
                i16 = !iKeyStepAnalyser$StepLogInfo3.f79267h.equals("ok") ? hVar.f432837c ? i18 : 2 : 0;
                Object[] objArr = new Object[4];
                objArr[0] = f79236x.format(Long.valueOf(iKeyStepAnalyser$StepLogInfo3.f79263d));
                if (x8.K0(str4)) {
                    str4 = str5;
                }
                i17 = 1;
                objArr[1] = str4;
                objArr[2] = iKeyStepAnalyser$StepLogInfo3.f79267h;
                c17 = 3;
                objArr[3] = iKeyStepAnalyser$StepLogInfo3.f79268i;
                String strConcat = String.format("%s %s:%s %s", objArr);
                int length5 = strConcat.length();
                long j18 = iKeyStepAnalyser$StepLogInfo3.f79269m;
                j17 = 0;
                if (j18 > 0) {
                    String str6 = String.format(" cost:%d ms", Long.valueOf(j18));
                    length = str6.length();
                    strConcat = strConcat.concat(str6);
                } else {
                    length = 0;
                }
                SpannableString spannableString3 = new SpannableString(strConcat);
                if (((HashMap) this.f79251v).containsKey(iKeyStepAnalyser$StepLogInfo3.f79265f)) {
                    spannableString3.setSpan(new ForegroundColorSpan(-65536), length5, length + length5, 33);
                }
                spannableString = spannableString3;
            }
            z81.b bVar = new z81.b(spannableString, i16);
            arrayList.add(bVar);
            ((HashMap) this.f79250u).put(str5, bVar);
            i27++;
            i18 = i17;
            c16 = c17;
            j16 = j17;
        }
        VerticalStepView verticalStepView = (VerticalStepView) findViewById(R.id.ni_);
        verticalStepView.f79306f = arrayList;
        verticalStepView.f79305e.setSteps(arrayList);
    }
}
