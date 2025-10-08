package cn2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import ki3.r2;

/* loaded from: classes7.dex */
public final class g0 implements r2, a {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f25450d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f25451e;

    /* renamed from: f, reason: collision with root package name */
    public final View f25452f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f25453g;

    /* renamed from: h, reason: collision with root package name */
    public final View f25454h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f25455i;

    /* renamed from: m, reason: collision with root package name */
    public AudioCacheInfo f25456m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f25457n;

    public g0(ViewGroup layout, ui3.z status) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f25450d = layout;
        this.f25451e = status;
        View viewFindViewById = layout.findViewById(R.id.loe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f25452f = viewFindViewById;
        View viewFindViewById2 = layout.findViewById(R.id.log);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = layout.findViewById(R.id.loi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f25453g = textView;
        View viewFindViewById4 = layout.findViewById(R.id.loh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f25454h = viewFindViewById4;
        View viewFindViewById5 = layout.findViewById(R.id.lof);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f25455i = (TextView) viewFindViewById5;
        this.f25457n = true;
        viewFindViewById.setOnClickListener(new f0(this));
        textView.setSelected(true);
        b(false);
    }

    public final void a(long j16) {
        AudioCacheInfo audioCacheInfo = this.f25456m;
        TextView textView = this.f25455i;
        if (audioCacheInfo == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(this.f25450d.getContext().getString(R.string.f1i, Integer.valueOf(fi5.d.b(j16 / 1000.0f))));
        }
    }

    public final void b(boolean z16) {
        if (this.f25457n != z16) {
            this.f25457n = z16;
            View view = this.f25454h;
            int i16 = z16 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin", "enableAddMusic", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin", "enableAddMusic", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void c() {
        AudioCacheInfo audioCacheInfo = this.f25456m;
        TextView textView = this.f25453g;
        if (audioCacheInfo == null) {
            textView.setText(is4.a.r(this.f25450d.getContext(), R.string.f1j));
            a(60000L);
        } else {
            ArrayList arrayList = audioCacheInfo != null ? audioCacheInfo.f146499h : null;
            if (arrayList == null || arrayList.isEmpty()) {
                AudioCacheInfo audioCacheInfo2 = this.f25456m;
                if (audioCacheInfo2 != null) {
                    string = audioCacheInfo2.f146508t;
                }
            } else {
                AudioCacheInfo audioCacheInfo3 = this.f25456m;
                String strC1 = x8.c1(audioCacheInfo3 != null ? audioCacheInfo3.f146499h : null, ",");
                StringBuilder sb6 = new StringBuilder();
                AudioCacheInfo audioCacheInfo4 = this.f25456m;
                sb6.append(audioCacheInfo4 != null ? audioCacheInfo4.f146508t : null);
                sb6.append(" - ");
                sb6.append(strC1);
                string = sb6.toString();
            }
            textView.setText(string);
        }
        textView.requestLayout();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f25452f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 0) {
            c();
        }
    }
}
