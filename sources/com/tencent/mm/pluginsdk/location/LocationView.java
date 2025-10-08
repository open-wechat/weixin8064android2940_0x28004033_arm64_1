package com.tencent.mm.pluginsdk.location;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import yo4.g;
import yo4.h;
import yo4.l;

/* loaded from: classes.dex */
public class LocationView extends LinearLayout implements h {

    /* renamed from: y */
    public static final /* synthetic */ int f178540y = 0;

    /* renamed from: d */
    public WeImageView f178541d;

    /* renamed from: e */
    public TextView f178542e;

    /* renamed from: f */
    public TextView f178543f;

    /* renamed from: g */
    public TextView f178544g;

    /* renamed from: h */
    public View f178545h;

    /* renamed from: i */
    public MMProcessBar f178546i;

    /* renamed from: m */
    public TextView f178547m;

    /* renamed from: n */
    public View f178548n;

    /* renamed from: o */
    public View f178549o;

    /* renamed from: p */
    public int f178550p;

    /* renamed from: q */
    public int f178551q;

    /* renamed from: r */
    public int f178552r;

    /* renamed from: s */
    public int f178553s;

    /* renamed from: t */
    public int f178554t;

    /* renamed from: u */
    public int f178555u;

    /* renamed from: v */
    public g f178556v;

    /* renamed from: w */
    public final float f178557w;

    /* renamed from: x */
    public final float f178558x;

    public LocationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // yo4.h
    public void a(String str, String str2) {
        View view = this.f178548n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setNormalState", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/pluginsdk/location/LocationView", "setNormalState", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f178545h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setNormalState", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/pluginsdk/location/LocationView", "setNormalState", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f178543f.setVisibility(8);
        if (x8.K0(str2)) {
            setLocationName(str);
        } else {
            setLocationName(str2);
        }
        setLocationNameColor(this.f178551q);
        setLocationIcon(R.raw.icons_filled_location);
        setLocationIconColor(this.f178550p);
    }

    @Override // yo4.h
    public void b(int i16) throws Resources.NotFoundException {
        this.f178546i.c(i16, this.f178554t);
        this.f178547m.setTextColor(this.f178555u);
    }

    @Override // yo4.h
    public void c() {
        View view = this.f178548n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/pluginsdk/location/LocationView", "setLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f178545h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/pluginsdk/location/LocationView", "setLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // yo4.h
    public void d() {
        View view = this.f178548n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setDefaultState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/pluginsdk/location/LocationView", "setDefaultState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f178545h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setDefaultState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/pluginsdk/location/LocationView", "setDefaultState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f178543f.setVisibility(8);
        setLocationName(getContext().getString(R.string.ggh));
        this.f178541d.setIconColor(this.f178552r);
        this.f178542e.setTextColor(this.f178553s);
        setLocationIcon(R.raw.icons_outlined_location);
    }

    public Location getLocation() {
        return new Location(this.f178557w, this.f178558x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // yo4.h
    public void setDefaultLoadingPBarColor(int i16) {
        this.f178554t = i16;
    }

    @Override // yo4.h
    public void setDefaultLoadingTipColor(int i16) {
        this.f178555u = i16;
    }

    @Override // yo4.h
    public void setDefaultStateIconColor(int i16) {
        this.f178552r = i16;
    }

    @Override // yo4.h
    public void setDefaultStateTextColor(int i16) {
        this.f178553s = i16;
    }

    @Override // yo4.h
    public void setIconColor(int i16) {
        this.f178550p = i16;
    }

    public void setLocationIcon(int i16) {
        this.f178541d.setImageResource(i16);
    }

    public void setLocationIconColor(int i16) {
        this.f178541d.setIconColor(i16);
    }

    @Override // yo4.h
    public void setLocationName(String str) {
        this.f178542e.setText(str);
    }

    public void setLocationNameColor(int i16) {
        this.f178542e.setTextColor(i16);
    }

    @Override // yo4.h
    public void setLocationRightTips(String str) {
        this.f178544g.setText(str);
        this.f178544g.setVisibility(0);
    }

    public void setLocationTipColor(int i16) {
        this.f178543f.setTextColor(i16);
    }

    @Override // yo4.h
    public void setLocationTips(String str) {
        this.f178543f.setText(str);
        this.f178543f.setVisibility(0);
    }

    @Override // yo4.h
    public void setOnClickLocationListener(g gVar) {
        this.f178556v = gVar;
    }

    @Override // yo4.h
    public void setSuggestView(String str) {
        View view = this.f178548n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setSuggestView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/pluginsdk/location/LocationView", "setSuggestView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f178545h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/location/LocationView", "setSuggestView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/pluginsdk/location/LocationView", "setSuggestView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f178543f.setVisibility(0);
        setLocationName(str);
        setLocationNameColor(this.f178551q);
        setLocationIcon(R.raw.icons_filled_location);
        setLocationIconColor(this.f178550p);
    }

    @Override // yo4.h
    public void setTextColor(int i16) {
        this.f178551q = i16;
    }

    public LocationView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f178557w = -85.0f;
        this.f178558x = -1000.0f;
        this.f178549o = View.inflate(getContext(), R.layout.bsn, this);
        this.f178541d = (WeImageView) findViewById(R.id.in7);
        this.f178542e = (TextView) findViewById(R.id.inn);
        this.f178543f = (TextView) findViewById(R.id.ino);
        this.f178544g = (TextView) findViewById(R.id.qup);
        this.f178545h = findViewById(R.id.inf);
        this.f178546i = (MMProcessBar) findViewById(R.id.inz);
        this.f178547m = (TextView) findViewById(R.id.io0);
        this.f178548n = findViewById(R.id.ink);
        setBackgroundResource(R.drawable.q2);
        this.f178549o.setOnClickListener(new l(this));
        setTextColor(getContext().getResources().getColor(R.color.m));
        setIconColor(getContext().getResources().getColor(R.color.m));
        setDefaultStateIconColor(getContext().getResources().getColor(R.color.a0c));
        setDefaultStateTextColor(getContext().getResources().getColor(R.color.a0c));
        setDefaultLoadingPBarColor(getContext().getResources().getColor(R.color.m));
        setDefaultLoadingTipColor(getContext().getResources().getColor(R.color.FG_2));
    }
}
