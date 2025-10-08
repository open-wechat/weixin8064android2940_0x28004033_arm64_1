package ke;

import android.view.View;
import android.view.inputmethod.InputConnection;
import io.flutter.embedding.engine.systemchannels.TextInputChannel;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class s1 implements d {
    @Override // ke.d
    public void a(InputConnection inputConnection) {
        z0.f288735a.a(inputConnection);
    }

    @Override // ke.d
    public void hideKeyboard() {
        z0.f288735a.hideKeyboard();
    }

    @Override // ke.d
    public void showKeyboard(View view, TextInputChannel.WxInputConfiguration wxInputConfiguration) throws JSONException {
        z0.f288735a.showKeyboard(view, wxInputConfiguration);
    }
}
