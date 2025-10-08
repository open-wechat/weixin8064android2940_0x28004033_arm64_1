package sz0;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.import_old_account_contactsStruct;
import com.tencent.mm.plugin.account.friend.ui.RecoverAccountUI1;

/* loaded from: classes7.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f359777d;

    /* renamed from: e */
    public final /* synthetic */ int f359778e;

    /* renamed from: f */
    public final /* synthetic */ RecoverAccountUI1 f359779f;

    public v0(RecoverAccountUI1 recoverAccountUI1, int i16, int i17) {
        this.f359779f = recoverAccountUI1;
        this.f359777d = i16;
        this.f359778e = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f359777d != 4) {
            import_old_account_contactsStruct import_old_account_contactsstruct = new import_old_account_contactsStruct();
            import_old_account_contactsstruct.f60210d = 2;
            import_old_account_contactsstruct.f60214h = 1;
            import_old_account_contactsstruct.k();
            return;
        }
        import_old_account_contactsStruct import_old_account_contactsstruct2 = new import_old_account_contactsStruct();
        import_old_account_contactsstruct2.f60210d = 2;
        import_old_account_contactsstruct2.f60214h = this.f359778e;
        import_old_account_contactsstruct2.k();
        this.f359779f.finish();
    }
}
