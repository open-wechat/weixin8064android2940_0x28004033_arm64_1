package bh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;

/* loaded from: classes7.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f15961d;

    public c3(d3 d3Var) {
        this.f15961d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PrepareBindXMailUI.K6(this.f15961d.f15970d);
    }
}
