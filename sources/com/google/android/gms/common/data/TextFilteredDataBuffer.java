package com.google.android.gms.common.data;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.data.TextFilterable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class TextFilteredDataBuffer<T> extends FilteredDataBuffer<T> implements TextFilterable {
    private final ArrayList<Integer> zzob;
    private AbstractDataBuffer<T> zzoc;
    private final String zzoo;
    private String zzop;
    private TextFilterable.StringFilter zzoq;
    private Locale zzor;

    public TextFilteredDataBuffer(AbstractDataBuffer<T> abstractDataBuffer, String str) {
        super(abstractDataBuffer);
        this.zzob = new ArrayList<>();
        this.zzoc = abstractDataBuffer;
        this.zzoo = str;
    }

    private final String zzh(String str) {
        String lowerCase = str.toLowerCase(this.zzor);
        StringBuilder sb6 = new StringBuilder();
        int length = lowerCase.length();
        for (int i16 = 0; i16 < length; i16++) {
            if (!Character.isIdentifierIgnorable(lowerCase.charAt(i16))) {
                sb6.append(lowerCase.charAt(i16));
            }
        }
        return sb6.toString();
    }

    @Override // com.google.android.gms.common.data.FilteredDataBuffer
    public final int computeRealPosition(int i16) {
        if (TextUtils.isEmpty(this.zzop)) {
            return i16;
        }
        if (i16 >= 0 && i16 < this.zzob.size()) {
            return this.zzob.get(i16).intValue();
        }
        StringBuilder sb6 = new StringBuilder(53);
        sb6.append("Position ");
        sb6.append(i16);
        sb6.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb6.toString());
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final int getCount() {
        return TextUtils.isEmpty(this.zzop) ? this.mDataBuffer.getCount() : this.zzob.size();
    }

    @Override // com.google.android.gms.common.data.TextFilterable
    public final void setFilterTerm(Context context, TextFilterable.StringFilter stringFilter, String str) {
        Preconditions.checkNotNull(stringFilter);
        this.zzop = str;
        this.zzoq = stringFilter;
        if (TextUtils.isEmpty(str)) {
            this.zzob.clear();
            return;
        }
        this.zzor = context.getResources().getConfiguration().locale;
        this.zzop = zzh(this.zzop);
        this.zzob.clear();
        AbstractDataBuffer<T> abstractDataBuffer = this.zzoc;
        DataHolder dataHolder = abstractDataBuffer.mDataHolder;
        String str2 = this.zzoo;
        boolean z16 = abstractDataBuffer instanceof EntityBuffer;
        int count = abstractDataBuffer.getCount();
        for (int i16 = 0; i16 < count; i16++) {
            int iZzi = z16 ? ((EntityBuffer) this.zzoc).zzi(i16) : i16;
            String string = dataHolder.getString(str2, iZzi, dataHolder.getWindowIndex(iZzi));
            if (!TextUtils.isEmpty(string) && this.zzoq.matches(zzh(string), this.zzop)) {
                this.zzob.add(Integer.valueOf(i16));
            }
        }
    }

    @Override // com.google.android.gms.common.data.TextFilterable
    public final void setFilterTerm(Context context, String str) {
        setFilterTerm(context, TextFilterable.CONTAINS, str);
    }
}
