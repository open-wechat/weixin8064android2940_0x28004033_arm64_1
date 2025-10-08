package cm1;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import pp4.u;

/* loaded from: classes3.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25122d;

    public h(CardBaseUI cardBaseUI) {
        this.f25122d = cardBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f25122d.getContext();
        ((g70.f) jVar).getClass();
        u.g(context);
    }
}
