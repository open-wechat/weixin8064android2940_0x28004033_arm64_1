package bm4;

import android.os.Message;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.plugin.wenote.ui.nativenote.voiceview.NoteVoiceView;
import com.tencent.mm.sdk.platformtools.q3;
import vz1.o1;

/* loaded from: classes13.dex */
public class g extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17018a;

    /* renamed from: b, reason: collision with root package name */
    public float f17019b;

    /* renamed from: c, reason: collision with root package name */
    public float f17020c;

    /* renamed from: d, reason: collision with root package name */
    public int f17021d;

    /* renamed from: e, reason: collision with root package name */
    public int f17022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NoteVoiceView f17023f;

    public g(NoteVoiceView noteVoiceView, e eVar) {
        this.f17023f = noteVoiceView;
    }

    public void b(int i16) {
        this.f17018a = false;
        float fV = o1.V(i16);
        this.f17019b = fV;
        this.f17020c = fV;
        NoteVoiceView noteVoiceView = this.f17023f;
        this.f17022e = is4.a.b(noteVoiceView.getContext(), 0);
        noteVoiceView.f178077g.setText(p6.b(noteVoiceView.getContext(), (int) (this.f17019b - this.f17020c)));
        noteVoiceView.f178078h.setText(p6.b(noteVoiceView.getContext(), (int) this.f17019b));
        float f16 = this.f17019b;
        TextView textView = noteVoiceView.f178078h;
        textView.setTag(R.id.nwn, textView.getContext().getString(R.string.k9k, "" + (((int) f16) / 60), "" + (((int) f16) % 60)));
        noteVoiceView.f178076f.setImageResource(R.raw.voicepost_beginicon);
        noteVoiceView.f178076f.setContentDescription(noteVoiceView.getContext().getResources().getString(R.string.f46491xf) + noteVoiceView.getContext().getResources().getString(R.string.h_i));
        noteVoiceView.f178075e.setWidth(this.f17022e);
    }

    public void c() {
        float f16 = 1.0f - (this.f17020c / this.f17019b);
        NoteVoiceView noteVoiceView = this.f17023f;
        int width = noteVoiceView.f178074d.getWidth();
        this.f17021d = ((int) (f16 * (width - r3))) + this.f17022e;
        noteVoiceView.f178077g.setText(p6.b(noteVoiceView.getContext(), (int) (this.f17019b - this.f17020c)));
        noteVoiceView.f178078h.setText(p6.b(noteVoiceView.getContext(), (int) this.f17019b));
        noteVoiceView.f178075e.setWidth(this.f17021d);
    }

    public void d(double d16, int i16, boolean z16) {
        NoteVoiceView noteVoiceView = this.f17023f;
        this.f17022e = is4.a.b(noteVoiceView.getContext(), 0);
        noteVoiceView.f178076f.setImageResource(R.raw.voicepost_beginicon);
        noteVoiceView.f178076f.setContentDescription(noteVoiceView.getContext().getResources().getString(R.string.f46491xf) + noteVoiceView.getContext().getResources().getString(R.string.h_i));
        c();
        if (z16) {
            noteVoiceView.f178076f.setImageResource(R.raw.voicepost_pauseicon);
            noteVoiceView.f178076f.setContentDescription(noteVoiceView.getContext().getResources().getString(R.string.f46482x5));
            sendEmptyMessage(4096);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f17020c = Math.max(0.0f, this.f17020c - 0.256f);
        c();
        if (this.f17020c <= 0.1f) {
            return;
        }
        sendEmptyMessageDelayed(4096, 256L);
    }
}
