package com.tencent.mm.plugin.address.ui;

import android.text.method.NumberKeyListener;

/* loaded from: classes13.dex */
public class o extends NumberKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceEditView f70230d;

    public o(InvoiceEditView invoiceEditView) {
        this.f70230d = invoiceEditView;
    }

    @Override // android.text.method.NumberKeyListener
    public char[] getAcceptedChars() {
        return this.f70230d.f70043d ? new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', ' '} : new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '-', '+', '_', '\u2014', ' ', ' ', '(', ')', '\uff08', '\uff09', '@', '~', '*', '&', '^', '%', '$', '#', '@', '!', ';', ':', '\uff1a', '\uff1b', '{', '}', '[', ']', '\uff5b', '\uff5d', '\u3010', '\u3011', '<', '>', '\u8f6c', '~', '`', '\u00b7', '=', '=', '+'};
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return 3;
    }
}
