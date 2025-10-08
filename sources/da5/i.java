package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;

/* loaded from: classes10.dex */
public class i implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209655a;

    /* renamed from: b, reason: collision with root package name */
    public static final i f209656b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209657c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209658d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209659e;

    static {
        Binding binding = new Binding();
        f209655a = binding;
        i iVar = new i();
        f209656b = iVar;
        Field field = new Field("msgId", iVar, 1, false, true);
        f209657c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("msgSvrId", iVar, 2, false, false);
        f209658d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        Field field3 = new Field("dyeingTemplateRedDotState", iVar, 3, false, false);
        f209659e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        binding.addIndex("PayReceiptMsgRecord_dyeingTemplateRedDotState_index", true, new StatementCreateIndex().ifNotExist().indexedBy(field3));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209657c, f209658d, f209659e};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209655a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        t tVar = (t) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            Long l16 = tVar.f209738a;
            if (l16 != null) {
                preparedStatement.bindInteger(l16, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId != 2) {
            if (fieldId != 3) {
                return;
            }
            preparedStatement.bindInteger(tVar.f209740c, i16);
        } else {
            Long l17 = tVar.f209739b;
            if (l17 != null) {
                preparedStatement.bindInteger(l17, i16);
            } else {
                preparedStatement.bindNull(i16);
            }
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return t.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        t tVar = (t) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId != 1) {
                if (fieldId != 2) {
                    if (fieldId == 3) {
                        tVar.f209740c = preparedStatement.getInt(i16);
                    }
                } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                    tVar.f209739b = Long.valueOf(preparedStatement.getLong(i16));
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                tVar.f209738a = Long.valueOf(preparedStatement.getLong(i16));
            }
            i16++;
        }
        return tVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
