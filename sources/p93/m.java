package p93;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeImageView f325863d;

    /* renamed from: e */
    public final /* synthetic */ MMImageView f325864e;

    /* renamed from: f */
    public final /* synthetic */ o f325865f;

    public m(WeImageView weImageView, MMImageView mMImageView, o oVar) {
        this.f325863d = weImageView;
        this.f325864e = mMImageView;
        this.f325865f = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeImageView weImageView = this.f325863d;
        weImageView.setVisibility(0);
        this.f325864e.setVisibility(8);
        if (this.f325865f.f325869i) {
            weImageView.setImageResource(R.raw.music_filled);
        } else {
            weImageView.setImageResource(R.raw.audio_filled);
        }
    }
}
