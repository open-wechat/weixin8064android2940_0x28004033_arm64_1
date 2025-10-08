package v4;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes4.dex */
public class e implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f378123d;

    /* renamed from: e, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f378124e;

    public e(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.f378124e = onAudioFocusChangeListener;
        this.f378123d = new Handler(handler.getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 2782386) {
            return false;
        }
        this.f378124e.onAudioFocusChange(message.arg1);
        return true;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i16) {
        Handler handler = this.f378123d;
        handler.sendMessage(Message.obtain(handler, 2782386, i16, 0));
    }
}
