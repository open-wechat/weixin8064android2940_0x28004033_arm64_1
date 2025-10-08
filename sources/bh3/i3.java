package bh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;

/* loaded from: classes7.dex */
public class i3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f16025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PrepareBindXMailUI f16026f;

    public i3(PrepareBindXMailUI prepareBindXMailUI, String str, String str2) {
        this.f16026f = prepareBindXMailUI;
        this.f16024d = str;
        this.f16025e = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = PrepareBindXMailUI.f145700q;
        this.f16026f.L6(this.f16024d, this.f16025e, "", "");
    }
}
