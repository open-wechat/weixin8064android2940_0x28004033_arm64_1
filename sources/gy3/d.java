package gy3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import fs2.w;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class d extends com.tencent.mm.ui.contact.item.a {
    public static final Pattern I = Pattern.compile(";");
    public CharSequence B;
    public CharSequence C;
    public View.OnClickListener D;
    public w E;
    public boolean F;
    public final c G;
    public final a H;

    public d(int i16) {
        super(4, i16);
        this.D = null;
        this.F = true;
        this.G = new c(this);
        this.H = new a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    @Override // com.tencent.mm.ui.contact.item.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r18, com.tencent.mm.ui.contact.item.b r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gy3.d.a(android.content.Context, com.tencent.mm.ui.contact.item.b):void");
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        SnsMethodCalculate.markStartTimeMs("getViewItem", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        SnsMethodCalculate.markEndTimeMs("getViewItem", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        return this.G;
    }
}
