package bg4;

import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.da0;
import wq4.up3;
import wq4.vn4;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f15720d;

    /* renamed from: e */
    public final /* synthetic */ ag4.h f15721e;

    /* renamed from: f */
    public final /* synthetic */ TextView f15722f;

    /* renamed from: g */
    public final /* synthetic */ n f15723g;

    public l(n nVar, EditText editText, ag4.h hVar, TextView textView) {
        this.f15723g = nVar;
        this.f15720d = editText;
        this.f15721e = hVar;
        this.f15722f = textView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.OpenECardProcess", "click verify btn", null);
        String string = this.f15720d.getText().toString();
        int length = string.length();
        n nVar = this.f15723g;
        if (length == 11) {
            nVar.f390011b.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
            vn4 vn4Var = (vn4) ((com.tencent.mm.modelbase.o) this.f15721e.getReqResp()).f66620a.f66594a;
            nVar.f15726d.f200444c.putInt("key_verify_scene", 2);
            nVar.f390011b.d(new ag4.h(r.F(nVar.f15726d), vn4Var.f412670e, vn4Var.f412671f, string, vn4Var.f412674i, nVar.f15726d.G(), true, false, 2, vn4Var.f412679q), true);
            return;
        }
        up3 up3Var = new up3();
        da0 da0Var = new da0();
        up3Var.f411837f = da0Var;
        da0Var.f397244d = nVar.f390010a.getString(R.string.bt3);
        up3Var.f411837f.f397245e = "#FA5151";
        da0 da0Var2 = new da0();
        up3Var.f411838g = da0Var2;
        da0Var2.f397244d = nVar.f390010a.getString(R.string.bt2);
        up3Var.f411838g.f397245e = "#0C4F8E";
        nVar.g(up3Var, this.f15722f);
    }
}
