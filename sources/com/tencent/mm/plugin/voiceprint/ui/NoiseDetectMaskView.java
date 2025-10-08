package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class NoiseDetectMaskView extends RelativeLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f166122i = 0;

    /* renamed from: d, reason: collision with root package name */
    public ProgressBar f166123d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f166124e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f166125f;

    /* renamed from: g, reason: collision with root package name */
    public Button f166126g;

    /* renamed from: h, reason: collision with root package name */
    public h f166127h;

    public NoiseDetectMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166123d = null;
        this.f166124e = null;
        this.f166124e = context;
        LayoutInflater.from(context).inflate(R.layout.f45358c81, this);
        oj.p0(((TextView) findViewById(R.id.p6i)).getPaint());
        this.f166123d = (ProgressBar) findViewById(R.id.f42496kd2);
        this.f166125f = (TextView) findViewById(R.id.f42495kd1);
        Button button = (Button) findViewById(R.id.f42497kd3);
        this.f166126g = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.voiceprint.ui.NoiseDetectMaskView$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = NoiseDetectMaskView.f166122i;
                NoiseDetectMaskView noiseDetectMaskView = this.f166128d;
                noiseDetectMaskView.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/NoiseDetectMaskView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", noiseDetectMaskView, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/NoiseDetectMaskView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", noiseDetectMaskView, array2);
                h hVar = noiseDetectMaskView.f166127h;
                if (hVar != null) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 5);
                    int i17 = VoiceCreateUI.F;
                    ((r) hVar).f166215a.S6();
                }
                ie0.a.h(noiseDetectMaskView, "com/tencent/mm/plugin/voiceprint/ui/NoiseDetectMaskView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(noiseDetectMaskView, "com/tencent/mm/plugin/voiceprint/ui/NoiseDetectMaskView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public void setOnClickRetryCallback(h hVar) {
        this.f166127h = hVar;
    }
}
