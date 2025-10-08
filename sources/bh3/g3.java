package bh3;

import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class g3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f16004d;

    /* renamed from: e */
    public final /* synthetic */ String f16005e;

    /* renamed from: f */
    public final /* synthetic */ String f16006f;

    /* renamed from: g */
    public final /* synthetic */ String f16007g;

    /* renamed from: h */
    public final /* synthetic */ PrepareBindXMailUI f16008h;

    public g3(PrepareBindXMailUI prepareBindXMailUI, EditText editText, String str, String str2, String str3) {
        this.f16008h = prepareBindXMailUI;
        this.f16004d = editText;
        this.f16005e = str;
        this.f16006f = str2;
        this.f16007g = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EditText editText = this.f16004d;
        if (editText.getText() == null || x8.J0(editText.getText())) {
            return;
        }
        String string = editText.getText().toString();
        int i17 = PrepareBindXMailUI.f145700q;
        this.f16008h.L6(this.f16005e, this.f16006f, this.f16007g, string);
    }
}
