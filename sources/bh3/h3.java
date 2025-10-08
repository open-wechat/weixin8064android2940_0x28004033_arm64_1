package bh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;

/* loaded from: classes7.dex */
public class h3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f16015d;

    /* renamed from: e */
    public final /* synthetic */ String f16016e;

    /* renamed from: f */
    public final /* synthetic */ String f16017f;

    /* renamed from: g */
    public final /* synthetic */ PrepareBindXMailUI f16018g;

    public h3(PrepareBindXMailUI prepareBindXMailUI, String str, String str2, String str3) {
        this.f16018g = prepareBindXMailUI;
        this.f16015d = str;
        this.f16016e = str2;
        this.f16017f = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = PrepareBindXMailUI.f145700q;
        this.f16018g.M6(this.f16015d, this.f16016e, this.f16017f);
    }
}
