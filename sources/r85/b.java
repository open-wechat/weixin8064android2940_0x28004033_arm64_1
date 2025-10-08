package r85;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.rc;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.h0;
import wk5.n0;

/* loaded from: classes.dex */
public final class b implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f343399a;

    public b(d dVar) {
        this.f343399a = dVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Intent intentPutStringArrayListExtra;
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        d dVar = this.f343399a;
        AppCompatActivity activity = dVar.getActivity();
        Intent intent2 = dVar.getActivity().getIntent();
        if (intent2 != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            o.d(stringExtra);
            h0.v(arrayList, n0.b0(stringExtra, new String[]{","}, false, 0, 6, null).toArray(new String[0]));
            intentPutStringArrayListExtra = intent2.putStringArrayListExtra("Select_Contact", arrayList);
        } else {
            intentPutStringArrayListExtra = null;
        }
        activity.setResult(-1, intentPutStringArrayListExtra);
        dVar.getActivity().finish();
    }
}
